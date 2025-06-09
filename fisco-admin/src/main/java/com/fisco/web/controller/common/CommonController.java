package com.fisco.web.controller.common;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.fisco.common.config.FiscoConfig;
import com.fisco.common.utils.file.FileUploadUtils;
import com.volcengine.service.visual.IVisualService;
import com.volcengine.service.visual.impl.VisualServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.fisco.common.constant.Constants;
import com.fisco.common.core.domain.AjaxResult;
import com.fisco.common.utils.StringUtils;
import com.fisco.common.utils.file.FileUtils;
import com.fisco.framework.config.ServerConfig;

/**
 * 通用请求处理
 *
 * @author fisco
 */
@RestController
@RequestMapping("/system")
public class CommonController
{
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);
    private final String string = "common/download";

    @Autowired
    private ServerConfig serverConfig;


    @GetMapping("/text2img")
    public ResponseEntity<String> generateImage(@RequestParam String prompt) {
        IVisualService visualService = VisualServiceImpl.getInstance();
        visualService.setAccessKey("AKLTZmVkZjVlYmYwYWUxNDYzODg3YTYxMjU5NGNmMmI0NDI");
        visualService.setSecretKey("WWpOa1ltTXhNVE16Tm1Wa05EWTJNamszTW1KbU5UZGlNamhrTTJKa1l6Yw==");

        JSONObject req=new JSONObject();
        req.put("req_key","jimeng_high_aes_general_v21_L");
        req.put("prompt",prompt);
        req.put("return_url",true);

        try {
            Object response = visualService.cvProcess(req);
            // 解析响应获取URL
            JSONObject jsonResponse = JSON.parseObject(JSON.toJSONString(response));
            String imageUrl = jsonResponse.getJSONObject("data").getString("image_urls");

            // 直接返回URL字符串
            return ResponseEntity.ok(imageUrl);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("参数错误: " + e.getMessage());
        }
    }
    /**
     * 通用下载请求
     *
     * @param fileName 文件名称
     * @param delete 是否删除
     */
    @GetMapping("common/download")
    public void fileDownload(String fileName, Boolean delete, HttpServletResponse response, HttpServletRequest request)
    {
        try
        {
            if (!FileUtils.isValidFilename(fileName))
            {
                throw new Exception(StringUtils.format("文件名称({})非法，不允许下载。 ", fileName));
            }
            String realFileName = System.currentTimeMillis() + fileName.substring(fileName.indexOf("_") + 1);
            String filePath = FiscoConfig.getDownloadPath() + fileName;

            response.setCharacterEncoding("utf-8");
            response.setContentType("multipart/form-data");
            response.setHeader("Content-Disposition",
                    "attachment;fileName=" + FileUtils.setFileDownloadHeader(request, realFileName));
            FileUtils.writeBytes(filePath, response.getOutputStream());
            if (delete)
            {
                FileUtils.deleteFile(filePath);
            }
        }
        catch (Exception e)
        {
            log.error("下载文件失败", e);
        }
    }

    /**
     * 通用上传请求
     */
    @PostMapping("/common/upload")
    public AjaxResult uploadFile(MultipartFile file) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = FiscoConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("fileName", fileName);
            ajax.put("url", url);
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 本地资源通用下载
     */
    @GetMapping("/common/download/resource")
    public void resourceDownload(String name, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        // 本地资源路径
        String localPath = FiscoConfig.getProfile();
        // 数据库资源地址
        String downloadPath = localPath + StringUtils.substringAfter(name, Constants.RESOURCE_PREFIX);
        // 下载名称
        String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
        response.setCharacterEncoding("utf-8");
        response.setContentType("multipart/form-data");
        response.setHeader("Content-Disposition",
                "attachment;fileName=" + FileUtils.setFileDownloadHeader(request, downloadName));
        FileUtils.writeBytes(downloadPath, response.getOutputStream());
    }
}