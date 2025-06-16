package com.fisco.demo;


import com.fisco.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/ipfs")
public class IPFSController {

    @Autowired
    private IPFSService ipfsService;

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        return ipfsService.addFile(file.getBytes());
    }

    @PostMapping("/upload/pdf")
    public String uploadPDF(@RequestParam("pdfFile") MultipartFile file) {
        try {
            String cid = ipfsService.addPDFFile(file);
            return cid;
        } catch (IOException e) {
            return "上传 PDF 失败: " + e.getMessage();
        }
    }

//    @GetMapping(value = "/download/{hash}", produces = MediaType.IMAGE_JPEG_VALUE)
//    public ResponseEntity<ByteArrayResource> downloadFile(@PathVariable String hash) throws IOException {
//        byte[] fileData =ipfsService.getFile(hash);
//        return ResponseEntity.ok()
//                .contentLength(fileData.length)
//                .contentType(MediaType.IMAGE_JPEG) // 根据图片类型调整
//                .body(new ByteArrayResource(fileData));
//    }
    @GetMapping(value = "/ipfs/download/{hash}")
    public ResponseEntity<ByteArrayResource> downloadFile(@PathVariable String hash) throws IOException {
        byte[] fileData = ipfsService.getFile(hash);
        if (fileData == null || fileData.length == 0) {
            throw new IOException("文件不存在或为空，CID: " + hash);
        }

        // 检测文件类型
        String contentType = detectContentType(fileData, hash);
        MediaType mediaType;
        String filename;

        switch (contentType) {
            case "application/pdf":
                mediaType = MediaType.APPLICATION_PDF;
                filename = "document.pdf";
                break;
            case "image/jpeg":
                mediaType = MediaType.IMAGE_JPEG;
                filename = "image.jpg";
                break;
            case "image/png":
                mediaType = MediaType.IMAGE_PNG;
                filename = "image.png";
                break;
            default:
                mediaType = MediaType.APPLICATION_OCTET_STREAM;
                filename = "file";
                break;
        }

        return ResponseEntity.ok()
                .contentLength(fileData.length)
                .contentType(mediaType)
                .header("Content-Disposition", "inline; filename=\"" + filename + "\"")
                .body(new ByteArrayResource(fileData));
    }

    private String detectContentType(byte[] data, String hash) {
        if (data.length >= 4 && data[0] == 0x25 && data[1] == 0x50 && data[2] == 0x44 && data[3] == 0x46) {
            return "application/pdf";
        }
        if (data.length >= 3 && data[0] == (byte) 0xFF && data[1] == (byte) 0xD8 && data[2] == (byte) 0xFF) {
            return "image/jpeg";
        }
        if (data.length >= 4 && data[0] == (byte) 0x89 && data[1] == 0x50 && data[2] == 0x4E && data[3] == 0x47) {
            return "image/png";
        }
        return "application/octet-stream";
    }

    // 新接口：用于 PDF
    @GetMapping(value = "/download/pdf/{hash}", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<ByteArrayResource> downloadPDFFile(@PathVariable String hash) throws IOException {
        byte[] fileData = ipfsService.getFile(hash);
        if (fileData == null || fileData.length == 0) {
            throw new IOException("PDF 文件不存在或为空，CID: " + hash);
        }

        // 可选：验证文件是否为 PDF
        if (fileData.length < 4 || fileData[0] != 0x25 || fileData[1] != 0x50 || fileData[2] != 0x44 || fileData[3] != 0x46) {
            throw new IllegalArgumentException("文件不是有效的 PDF，CID: " + hash);
        }

        return ResponseEntity.ok()
                .contentLength(fileData.length)
                .contentType(MediaType.APPLICATION_PDF)
                .header("Content-Disposition", "inline; filename=\"document.pdf\"")
                .body(new ByteArrayResource(fileData));
    }
}