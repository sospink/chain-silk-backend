package com.fisco.traces.utils;

import com.fisco.traces.config.ArmProperties;
import com.jcraft.jsch.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * SSH Shell长连接管理器
 * 复用自 dunhuang-murals-backend，用于远程控制 JetArm 机械臂
 */
@Component
public class SshShellManager {

    @Autowired
    private ArmProperties armProperties;
    
    private static final Logger logger = LoggerFactory.getLogger(SshShellManager.class);
    private static final String SSH_USER = "ubuntu";
    private static final String SSH_PASSWORD = "ubuntu";
    private static final int SSH_PORT = 22;
    
    private Session session;
    private ChannelShell channelShell;
    private PrintWriter writer;
    private BufferedReader reader;
    private BufferedReader errorReader;
    
    private boolean isConnected = false;
    private boolean ros2Initialized = false;
    
    /**
     * 建立SSH长连接并初始化ROS2环境
     */
    public synchronized boolean connect() {
        try {
            if (isConnected) {
                return true;
            }
            
            JSch jsch = new JSch();
            session = jsch.getSession(SSH_USER, armProperties.host, SSH_PORT);
            session.setPassword(SSH_PASSWORD);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect(30000);
            
            // 创建Shell通道
            channelShell = (ChannelShell) session.openChannel("shell");
            
            // 设置输入输出流
            PipedInputStream pipeIn = new PipedInputStream();
            PipedOutputStream pipeOut = new PipedOutputStream(pipeIn);
            channelShell.setInputStream(pipeIn);
            channelShell.setOutputStream(System.out);
            
            // 获取输入输出流
            InputStream inputStream = channelShell.getInputStream();
            InputStream errorStream = channelShell.getExtInputStream();
            
            channelShell.connect();
            
            writer = new PrintWriter(pipeOut, true);
            reader = new BufferedReader(new InputStreamReader(inputStream));
            errorReader = new BufferedReader(new InputStreamReader(errorStream));
            
            isConnected = true;
            
            // 等待shell准备就绪
            Thread.sleep(2000);
            
            // 初始化ROS2环境
            initializeRos2Environment();
            
            logger.info("SSH Shell长连接建立成功，ROS2环境已初始化");
            return true;
            
        } catch (Exception e) {
            logger.error("SSH Shell连接失败: {}", e.getMessage(), e);
            disconnect();
            return false;
        }
    }
    
    /**
     * 初始化ROS2环境
     */
    private void initializeRos2Environment() {
        try {
            executeCommand("source /opt/ros/humble/setup.bash");
            Thread.sleep(1000);
            
            executeCommand("source ~/ros2_ws/install/setup.bash 2>/dev/null || echo 'workspace setup not found'");
            Thread.sleep(1000);
            
            executeCommand("cd ~/ros2_ws/src");
            Thread.sleep(500);
            
            String result = executeCommandWithResult("echo $ROS_DISTRO", 3000);
            if (result.contains("humble")) {
                ros2Initialized = true;
                logger.info("ROS2环境初始化成功: {}", result.trim());
            } else {
                logger.warn("ROS2环境可能未正确初始化: {}", result.trim());
            }
            
        } catch (Exception e) {
            logger.error("ROS2环境初始化失败: {}", e.getMessage(), e);
        }
    }
    
    /**
     * 执行命令（无返回值）
     */
    public void executeCommand(String command) {
        if (!isConnected) {
            throw new RuntimeException("SSH连接未建立");
        }
        logger.info("执行命令: {}", command);
        writer.println(command);
        writer.flush();
    }
    
    /**
     * 执行命令并获取结果
     */
    public String executeCommandWithResult(String command, long timeoutMs) {
        if (!isConnected) {
            throw new RuntimeException("SSH连接未建立");
        }
        
        try {
            logger.info("执行命令并等待结果: {}", command);
            writer.println(command);
            writer.println("echo '<<<COMMAND_END>>>'");
            writer.flush();
            
            StringBuilder result = new StringBuilder();
            String line;
            long startTime = System.currentTimeMillis();
            
            while ((System.currentTimeMillis() - startTime) < timeoutMs) {
                if (reader.ready()) {
                    line = reader.readLine();
                    if (line != null) {
                        if (line.contains("<<<COMMAND_END>>>")) {
                            break;
                        }
                        result.append(line).append("\n");
                    }
                }
                Thread.sleep(100);
            }
            
            return result.toString();
            
        } catch (Exception e) {
            logger.error("执行命令失败: {}", e.getMessage(), e);
            return "Error: " + e.getMessage();
        }
    }
    
    /**
     * 执行ROS2 Python脚本
     */
    public CompletableFuture<String> executeRos2Script(String scriptName) {
        return CompletableFuture.supplyAsync(() -> {
            if (!isConnected || !ros2Initialized) {
                return "Error: SSH连接或ROS2环境未就绪";
            }

            try {
                logger.info("执行ROS2脚本: {}", scriptName);
                executeCommand("cd ~/ros2_ws/src");
                Thread.sleep(500);
                String command = "python3 " + scriptName;
                return executeCommandWithResult(command, 300000);
            } catch (Exception e) {
                logger.error("执行ROS2脚本失败: {}", e.getMessage(), e);
                return "Error: " + e.getMessage();
            }
        });
    }

    /**
     * 流式执行ROS2脚本，实时获取输出
     */
    public void executeRos2ScriptStreaming(String scriptName, StreamOutputCallback callback) {
        if (!isConnected || !ros2Initialized) {
            callback.onError("SSH连接或ROS2环境未就绪");
            return;
        }

        CompletableFuture.runAsync(() -> {
            try {
                logger.info("流式执行ROS2脚本: {}", scriptName);
                executeCommand("cd ~/ros2_ws/src");
                Thread.sleep(500);

                String command = "python3 " + scriptName;
                logger.info("发送命令: {}", command);
                writer.println(command);
                writer.flush();

                callback.onStart("脚本开始执行: " + scriptName);

                StringBuilder fullOutput = new StringBuilder();
                String line;
                long startTime = System.currentTimeMillis();
                long lastOutputTime = startTime;
                boolean scriptFinished = false;

                while (!scriptFinished && (System.currentTimeMillis() - startTime) < 300000) {
                    try {
                        if (reader.ready()) {
                            line = reader.readLine();
                            if (line != null) {
                                lastOutputTime = System.currentTimeMillis();
                                fullOutput.append(line).append("\n");
                                callback.onOutput(line);

                                if (line.contains("测试完成") || line.contains("程序结束") ||
                                    line.contains("KeyboardInterrupt") || line.contains("Traceback")) {
                                    scriptFinished = true;
                                }
                            }
                        } else {
                            if (System.currentTimeMillis() - lastOutputTime > 30000) {
                                logger.info("30秒无输出，检查脚本状态");
                                writer.println("");
                                writer.flush();
                                Thread.sleep(1000);

                                if (!reader.ready()) {
                                    logger.info("脚本可能已完成");
                                    scriptFinished = true;
                                }
                            }
                            Thread.sleep(100);
                        }
                    } catch (Exception e) {
                        logger.warn("读取输出时出错: {}", e.getMessage());
                        Thread.sleep(500);
                    }
                }

                if (scriptFinished) {
                    callback.onComplete(fullOutput.toString());
                    logger.info("ROS2脚本执行完成");
                } else {
                    callback.onTimeout("脚本执行超时");
                    logger.warn("ROS2脚本执行超时");
                }

            } catch (Exception e) {
                logger.error("流式执行ROS2脚本失败: {}", e.getMessage(), e);
                callback.onError("执行失败: " + e.getMessage());
            }
        });
    }

    /**
     * 流式输出回调接口
     */
    public interface StreamOutputCallback {
        void onStart(String message);
        void onOutput(String line);
        void onComplete(String fullOutput);
        void onError(String error);
        void onTimeout(String message);
    }
    
    /**
     * 检查连接状态
     */
    public boolean isConnected() {
        return isConnected && session != null && session.isConnected() && 
               channelShell != null && channelShell.isConnected();
    }
    
    /**
     * 检查ROS2环境状态
     */
    public boolean isRos2Ready() {
        return isConnected() && ros2Initialized;
    }
    
    /**
     * 断开连接
     */
    public synchronized void disconnect() {
        logger.info("开始断开SSH Shell连接...");

        try {
            if (writer != null && isConnected) {
                try {
                    writer.println("exit");
                    writer.flush();
                    Thread.sleep(500);
                } catch (Exception e) {
                    logger.warn("发送退出命令失败: {}", e.getMessage());
                }
            }

            if (writer != null) {
                try { writer.close(); } catch (Exception e) { logger.warn("关闭Writer失败: {}", e.getMessage()); }
                writer = null;
            }

            if (reader != null) {
                try { reader.close(); } catch (Exception e) { logger.warn("关闭Reader失败: {}", e.getMessage()); }
                reader = null;
            }

            if (errorReader != null) {
                try { errorReader.close(); } catch (Exception e) { logger.warn("关闭ErrorReader失败: {}", e.getMessage()); }
                errorReader = null;
            }

            if (channelShell != null) {
                try { if (channelShell.isConnected()) channelShell.disconnect(); } catch (Exception e) { logger.warn("断开ChannelShell失败: {}", e.getMessage()); }
                channelShell = null;
            }

            if (session != null) {
                try { if (session.isConnected()) session.disconnect(); } catch (Exception e) { logger.warn("断开SSH Session失败: {}", e.getMessage()); }
                session = null;
            }

            isConnected = false;
            ros2Initialized = false;
            logger.info("SSH Shell连接已完全断开");

        } catch (Exception e) {
            logger.error("断开SSH连接时出错: {}", e.getMessage(), e);
            isConnected = false;
            ros2Initialized = false;
            writer = null;
            reader = null;
            errorReader = null;
            channelShell = null;
            session = null;
        }
    }

    /**
     * 获取连接详细状态
     */
    public Map<String, Object> getConnectionDetails() {
        Map<String, Object> details = new HashMap<>();
        details.put("isConnected", isConnected);
        details.put("ros2Initialized", ros2Initialized);
        details.put("sessionConnected", session != null && session.isConnected());
        details.put("channelConnected", channelShell != null && channelShell.isConnected());
        details.put("writerAvailable", writer != null);
        details.put("readerAvailable", reader != null);
        return details;
    }
    
    /**
     * 重新连接
     */
    public boolean reconnect() {
        disconnect();
        return connect();
    }
}
