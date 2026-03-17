package com.fisco.traces.controller.ai;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.config.ArmProperties;
import com.fisco.traces.utils.SshShellManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.HashMap;
import java.util.Map;

/**
 * SSH Shell 机械臂控制接口
 * 复用自 dunhuang-murals-backend，适配主项目响应格式
 * 
 * 前端实际调用的接口：
 * 1. GET  /ssh-shell/device-config          — 获取设备配置（摄像头IP等）
 * 2. POST /ssh-shell/connect                — 建立SSH连接
 * 3. GET  /ssh-shell/execute/ros2-script-stream — SSE流式执行脚本
 * 4. POST /ssh-shell/force-close            — 强制关闭连接
 */
@RestController
@RequestMapping("/ssh-shell")
public class SshShellController {

    private static final Logger log = LoggerFactory.getLogger(SshShellController.class);

    @Autowired
    private SshShellManager sshShellManager;

    @Autowired
    private ArmProperties armProperties;

    /**
     * 获取设备配置（摄像头IP等）
     * 前端用此接口获取深度相机的连接地址，与 SSH 控制共用同一台 Jetson Nano
     */
    @GetMapping("/device-config")
    public AjaxResult getDeviceConfig() {
        Map<String, Object> config = new HashMap<>();
        config.put("host", armProperties.host);
        config.put("videoPort", armProperties.videoPort);
        config.put("videoTopic", armProperties.videoTopic);
        return AjaxResult.success(config);
    }

    /**
     * 建立SSH连接并初始化ROS2环境
     */
    @PostMapping("/connect")
    public AjaxResult connect() {
        try {
            log.info("收到SSH连接请求，目标主机: {}", armProperties.host);
            boolean connected = sshShellManager.connect();

            Map<String, Object> data = new HashMap<>();
            data.put("connected", connected);
            data.put("ros2Ready", sshShellManager.isRos2Ready());
            data.put("host", armProperties.host);

            if (connected) {
                data.put("message", "SSH连接成功，ROS2环境" + (sshShellManager.isRos2Ready() ? "已就绪" : "未就绪"));
                log.info("SSH连接成功");
                return AjaxResult.success(data);
            } else {
                data.put("message", "SSH连接失败");
                log.warn("SSH连接失败");
                return AjaxResult.error("SSH连接失败", data);
            }
        } catch (Exception e) {
            log.error("SSH连接异常: {}", e.getMessage(), e);
            return AjaxResult.error("SSH连接异常: " + e.getMessage());
        }
    }

    /**
     * SSE 流式执行 ROS2 脚本（前端主要使用的扫描接口）
     */
    @GetMapping("/execute/ros2-script-stream")
    public SseEmitter executeRos2ScriptStream() {
        SseEmitter emitter = new SseEmitter(500000L); // 5分钟超时

        String scriptName = "arm_basic_test.py";
        log.info("收到流式执行ROS2脚本请求: {}", scriptName);

        if (!sshShellManager.isConnected()) {
            try {
                emitter.send(SseEmitter.event()
                    .name("error")
                    .data("SSH未连接，请先建立连接"));
                emitter.complete();
            } catch (Exception e) {
                log.error("发送错误事件失败", e);
            }
            return emitter;
        }

        sshShellManager.executeRos2ScriptStreaming(scriptName, new SshShellManager.StreamOutputCallback() {
            @Override
            public void onStart(String message) {
                try {
                    emitter.send(SseEmitter.event()
                        .name("start")
                        .data(message));
                } catch (Exception e) {
                    log.error("发送start事件失败", e);
                }
            }

            @Override
            public void onOutput(String line) {
                try {
                    emitter.send(SseEmitter.event()
                        .name("output")
                        .data(line));
                } catch (Exception e) {
                    log.warn("发送output事件失败: {}", e.getMessage());
                }
            }

            @Override
            public void onComplete(String fullOutput) {
                try {
                    emitter.send(SseEmitter.event()
                        .name("complete")
                        .data("脚本执行完成"));
                    emitter.complete();
                } catch (Exception e) {
                    log.error("发送complete事件失败", e);
                }
            }

            @Override
            public void onError(String error) {
                try {
                    emitter.send(SseEmitter.event()
                        .name("error")
                        .data(error));
                    emitter.complete();
                } catch (Exception e) {
                    log.error("发送error事件失败", e);
                }
            }

            @Override
            public void onTimeout(String message) {
                try {
                    emitter.send(SseEmitter.event()
                        .name("timeout")
                        .data(message));
                    emitter.complete();
                } catch (Exception e) {
                    log.error("发送timeout事件失败", e);
                }
            }
        });

        emitter.onCompletion(() -> log.info("SSE连接关闭"));
        emitter.onTimeout(() -> {
            log.warn("SSE连接超时");
            emitter.complete();
        });

        return emitter;
    }

    /**
     * 强制关闭SSH连接
     */
    @PostMapping("/force-close")
    public AjaxResult forceClose() {
        log.info("收到强制关闭SSH连接请求");
        try {
            Map<String, Object> beforeState = new HashMap<>();
            beforeState.put("connected", sshShellManager.isConnected());
            beforeState.put("ros2Ready", sshShellManager.isRos2Ready());

            sshShellManager.disconnect();

            // 等待断开完成
            Thread.sleep(1000);

            Map<String, Object> afterState = new HashMap<>();
            afterState.put("connected", sshShellManager.isConnected());
            afterState.put("ros2Ready", sshShellManager.isRos2Ready());

            Map<String, Object> data = new HashMap<>();
            data.put("message", "SSH连接已关闭");
            data.put("beforeState", beforeState);
            data.put("afterState", afterState);

            log.info("SSH连接已关闭");
            return AjaxResult.success(data);
        } catch (Exception e) {
            log.error("关闭SSH连接失败: {}", e.getMessage(), e);
            return AjaxResult.error("关闭失败: " + e.getMessage());
        }
    }

    /**
     * 获取连接状态
     */
    @GetMapping("/status")
    public AjaxResult getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("connected", sshShellManager.isConnected());
        status.put("ros2Ready", sshShellManager.isRos2Ready());
        return AjaxResult.success(status);
    }
}
