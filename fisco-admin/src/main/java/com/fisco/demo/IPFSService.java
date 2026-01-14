package com.fisco.demo;

import io.ipfs.api.IPFS;
import io.ipfs.api.MerkleNode;
import io.ipfs.api.NamedStreamable;
import io.ipfs.multihash.Multihash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class IPFSService {

    private final IPFSProperties ipfsProperties;
    private final IPFS ipfs;

    @Autowired
    public IPFSService(IPFSProperties ipfsProperties) {
        this.ipfsProperties = ipfsProperties;
        String connectionString = ipfsProperties.getConnectionString();
        System.out.println("Initializing IPFS with connection: " + connectionString);
        this.ipfs = new IPFS(connectionString);
    }

    public String addFile(byte[] data) throws IOException {
        NamedStreamable.ByteArrayWrapper file = new NamedStreamable.ByteArrayWrapper(data);
        List<MerkleNode> addResult = ipfs.add(file);
        return addResult.get(0).hash.toBase58();
    }

    public byte[] getFile(String hash) throws IOException {
        Multihash filePointer = Multihash.fromBase58(hash);
        return ipfs.cat(filePointer);
    }
    // 新方法：专门上传 PDF 文件
    public String addPDFFile(MultipartFile file) throws IOException {
        // 校验文件是否为空
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("PDF 文件不能为空");
        }

        // 校验文件类型是否为 PDF
        String contentType = file.getContentType();
        if (!"application/pdf".equalsIgnoreCase(contentType)) {
            throw new IllegalArgumentException("文件必须是 PDF 格式，当前类型: " + contentType);
        }

        // 获取文件数据
        byte[] data = file.getBytes();
        System.out.println("Uploading PDF: " + file.getOriginalFilename() + ", size: " + data.length);

        // 上传到 IPFS
        NamedStreamable.ByteArrayWrapper fileWrapper = new NamedStreamable.ByteArrayWrapper(file.getOriginalFilename(), data);
        List<MerkleNode> addResult = ipfs.add(fileWrapper);
        return addResult.get(0).hash.toBase58();
    }
}