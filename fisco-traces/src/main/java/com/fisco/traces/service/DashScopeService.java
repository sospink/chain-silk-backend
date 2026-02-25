package com.fisco.traces.service;

import com.fisco.traces.config.DashScopeConfig;
import com.fisco.traces.domain.dto.req.ImageReq;
import com.fisco.traces.domain.dto.resp.ai.ImageResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * 阿里云通义万相服务类
 */
@Service
public class DashScopeService {

    private static final Logger log = LoggerFactory.getLogger(DashScopeService.class);

    @Autowired
    private DashScopeConfig dashScopeConfig;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 调用阿里云文生图API（同步等待结果）
     *
     * @param imageReq 图像生成请求参数
     * @return 图像生成响应
     */
    public ImageResponse generateImage(ImageReq imageReq) {
        try {
            // 步骤1：创建任务
            log.info("开始创建阿里云文生图任务，prompt: {}", imageReq.getPrompt());
            String taskId = createTask(imageReq);
            log.info("任务创建成功，taskId: {}", taskId);

            // 步骤2：轮询查询结果
            log.info("开始轮询查询任务结果...");
            ImageResponse result = pollTaskResult(taskId);
            log.info("任务执行成功，状态: {}", result.getOutput().getTaskStatus());

            return result;
        } catch (Exception e) {
            log.error("调用阿里云API失败", e);
            throw new RuntimeException("调用阿里云API失败: " + e.getMessage(), e);
        }
    }

    /**
     * 创建文生图任务
     *
     * @param imageReq 请求参数
     * @return 任务ID
     */
    private String createTask(ImageReq imageReq) throws Exception {
        // 构建请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", dashScopeConfig.getModel());

        // input参数
        Map<String, Object> input = new HashMap<>();
        input.put("prompt", imageReq.getPrompt());
        if (imageReq.getNegative_prompt() != null && !imageReq.getNegative_prompt().isEmpty()) {
            input.put("negative_prompt", imageReq.getNegative_prompt());
        }
        requestBody.put("input", input);

        // parameters参数
        Map<String, Object> parameters = new HashMap<>();
        if (imageReq.getSize() != null && !imageReq.getSize().isEmpty()) {
            parameters.put("size", imageReq.getSize());
        } else {
            parameters.put("size", "1024*1024"); // 默认尺寸
        }
        if (imageReq.getCount() != null) {
            parameters.put("n", imageReq.getCount());
        } else {
            parameters.put("n", 1); // 默认生成1张
        }
        if (imageReq.getSeed() != null) {
            parameters.put("seed", imageReq.getSeed());
        }
        requestBody.put("parameters", parameters);

        // 构建请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + dashScopeConfig.getApiKey());
        headers.set("X-DashScope-Async", "enable"); // 异步调用

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        // 发送请求
        ResponseEntity<String> response = restTemplate.postForEntity(
                dashScopeConfig.getCreateTaskUrl(),
                entity,
                String.class
        );

        // 解析响应
        ImageResponse imageResponse = objectMapper.readValue(response.getBody(), ImageResponse.class);
        return imageResponse.getOutput().getTaskId();
    }

    /**
     * 轮询查询任务结果
     *
     * @param taskId 任务ID
     * @return 图像生成响应
     */
    private ImageResponse pollTaskResult(String taskId) throws Exception {
        int attempts = 0;
        int maxAttempts = dashScopeConfig.getPolling().getMaxAttempts();
        long intervalMs = dashScopeConfig.getPolling().getIntervalMs();

        while (attempts < maxAttempts) {
            attempts++;
            log.info("第{}次查询任务状态，taskId: {}", attempts, taskId);

            ImageResponse response = queryTask(taskId);
            String taskStatus = response.getOutput().getTaskStatus();

            log.info("任务状态: {}", taskStatus);

            if ("SUCCEEDED".equals(taskStatus)) {
                // 任务成功
                return response;
            } else if ("FAILED".equals(taskStatus)) {
                // 任务失败
                throw new RuntimeException("任务执行失败，taskId: " + taskId);
            } else if ("PENDING".equals(taskStatus) || "RUNNING".equals(taskStatus)) {
                // 任务进行中，继续轮询
                Thread.sleep(intervalMs);
            } else {
                // 未知状态
                throw new RuntimeException("未知任务状态: " + taskStatus);
            }
        }

        throw new RuntimeException("任务超时，已轮询" + maxAttempts + "次");
    }

    /**
     * 查询任务状态
     *
     * @param taskId 任务ID
     * @return 图像生成响应
     */
    private ImageResponse queryTask(String taskId) throws Exception {
        // 构建请求头
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + dashScopeConfig.getApiKey());

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        // 发送GET请求
        String url = dashScopeConfig.getQueryTaskUrl() + "/" + taskId;
        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                String.class
        );

        // 解析响应
        return objectMapper.readValue(response.getBody(), ImageResponse.class);
    }
}
