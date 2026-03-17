package com.fisco.traces.controller.ai;

import com.fisco.common.constant.HttpStatus;
import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.domain.dto.req.ImageReq;
import com.fisco.traces.domain.dto.resp.ai.ImageNftRep;
import com.fisco.traces.domain.dto.resp.ai.ImageResponse;
import com.fisco.traces.domain.dto.resp.ai.Result;
import com.fisco.traces.service.DashScopeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class LargeModelApi {

    private static final Logger log = LoggerFactory.getLogger(LargeModelApi.class);

    @Autowired
    private DashScopeService dashScopeService;

    /**
     * 文生图接口 - 调用阿里云通义万相API
     *
     * @param imageReq 图像生成请求参数
     * @return 图像生成结果
     */
    @PostMapping(value = "/wanXBasicCall", produces = "application/json")
    public AjaxResult wanXBasicCall(@RequestBody ImageReq imageReq) {
        long startAt = System.currentTimeMillis();
        try {
            String validateMsg = validateReq(imageReq);
            if (validateMsg != null) {
                return AjaxResult.error(HttpStatus.BAD_REQUEST, validateMsg);
            }
            log.info("收到文生图请求，intent=image, prompt={}, count={}, size={}",
                    imageReq.getPrompt(), imageReq.getCount(), imageReq.getSize());

            // 直接调用阿里云API（内部已实现异步轮询）
            ImageResponse imageResponse = dashScopeService.generateImage(imageReq);
            if (imageResponse == null || imageResponse.getOutput() == null) {
                return AjaxResult.error("文生图失败: 返回结果为空");
            }

            // 提取响应数据
            String requestId = imageResponse.getRequestId();
            String taskId = imageResponse.getOutput().getTaskId();
            Result[] urlValue = imageResponse.getOutput().getResults();
            if (urlValue == null) {
                urlValue = new Result[0];
            }

            // 构建返回结果
            ImageNftRep imageNftRep = new ImageNftRep();
            imageNftRep.setRequestId(requestId);
            imageNftRep.setTaskId(taskId);
            imageNftRep.setUrl(urlValue);

            log.info("文生图请求成功，intent=image, taskId={}, 图片数量={}, costMs={}",
                    taskId, urlValue.length, System.currentTimeMillis() - startAt);
            return AjaxResult.success(imageNftRep);
        } catch (Exception e) {
            log.error("文生图请求失败，intent=image, costMs={}", System.currentTimeMillis() - startAt, e);
            return AjaxResult.error("文生图失败: " + e.getMessage());
        }
    }

    private String validateReq(ImageReq imageReq) {
        if (imageReq == null) {
            return "请求体不能为空";
        }
        if (imageReq.getPrompt() == null || imageReq.getPrompt().trim().isEmpty()) {
            return "prompt 不能为空";
        }
        Integer count = imageReq.getCount();
        if (count != null && (count < 1 || count > 4)) {
            return "count 仅支持 1~4";
        }
        String size = imageReq.getSize();
        if (size != null && !size.trim().isEmpty() && !"1024*1024".equals(size.trim())) {
            return "size 仅支持 1024*1024";
        }
        return null;
    }
}
