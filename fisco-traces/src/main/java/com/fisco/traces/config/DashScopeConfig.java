package com.fisco.traces.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author ：Pink
 * @date ：2025/1/25
 * @description：阿里云通义万相配置类
 * @version: 1.0
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "dashscope")
public class DashScopeConfig {
    
    /**
     * API Key
     */
    private String apiKey;
    
    /**
     * 模型版本
     */
    private String model;
    
    /**
     * 基础URL
     */
    private String baseUrl;
    
    /**
     * 创建任务URL
     */
    private String createTaskUrl;
    
    /**
     * 查询任务URL
     */
    private String queryTaskUrl;
    
    /**
     * 轮询配置
     */
    private PollingConfig polling;
    
    @Data
    public static class PollingConfig {
        /**
         * 最大轮询次数
         */
        private Integer maxAttempts;
        
        /**
         * 轮询间隔（毫秒）
         */
        private Long intervalMs;
        
        /**
         * 超时时间（毫秒）
         */
        private Long timeoutMs;
    }
}
