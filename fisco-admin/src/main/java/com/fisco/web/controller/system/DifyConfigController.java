package com.fisco.web.controller.system;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.web.config.DifyProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Dify 配置下发（给前端读取，避免前端硬编码服务器地址）
 */
@RestController
@RequestMapping("/system/dify")
public class DifyConfigController {

    @Autowired
    private DifyProperties difyProperties;

    /**
     * 获取 Dify 配置（匿名可访问）
     */
    @GetMapping("/config")
    public AjaxResult getConfig() {
        Map<String, Object> data = new HashMap<>();
        data.put("assistantBaseUrl", difyProperties.getAssistantBaseUrl());
        data.put("assistantToken", difyProperties.getAssistantToken());
        data.put("knowledgeBaseChatUrl", difyProperties.getKnowledgeBaseChatUrl());
        return AjaxResult.success(data);
    }
}

