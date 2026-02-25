package com.fisco.web.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Dify 相关配置（用于前端全局助手、知识库问答的 URL 下发）
 */
@Component
@ConfigurationProperties(prefix = "dify")
public class DifyProperties {

    /**
     * 全局助手 baseUrl（用于 embed.min.js 与 difyChatbotConfig.baseUrl）
     */
    private String assistantBaseUrl;

    /**
     * 全局助手 token（用于 difyChatbotConfig.token，同时也可作为 embed script 的 id）
     */
    private String assistantToken;

    /**
     * 知识库问答 iframe 地址（完整 URL）
     */
    private String knowledgeBaseChatUrl;

    public String getAssistantBaseUrl() {
        return assistantBaseUrl;
    }

    public void setAssistantBaseUrl(String assistantBaseUrl) {
        this.assistantBaseUrl = assistantBaseUrl;
    }

    public String getAssistantToken() {
        return assistantToken;
    }

    public void setAssistantToken(String assistantToken) {
        this.assistantToken = assistantToken;
    }

    public String getKnowledgeBaseChatUrl() {
        return knowledgeBaseChatUrl;
    }

    public void setKnowledgeBaseChatUrl(String knowledgeBaseChatUrl) {
        this.knowledgeBaseChatUrl = knowledgeBaseChatUrl;
    }
}

