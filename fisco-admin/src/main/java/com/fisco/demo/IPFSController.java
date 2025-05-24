package com.fisco.demo;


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

    @GetMapping(value = "/download/{hash}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<ByteArrayResource> downloadFile(@PathVariable String hash) throws IOException {
        byte[] fileData =ipfsService.getFile(hash);
        return ResponseEntity.ok()
                .contentLength(fileData.length)
                .contentType(MediaType.IMAGE_JPEG) // 根据图片类型调整
                .body(new ByteArrayResource(fileData));
    }
}