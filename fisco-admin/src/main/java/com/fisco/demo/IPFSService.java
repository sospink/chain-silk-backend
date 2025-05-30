package com.fisco.demo;

import io.ipfs.api.IPFS;
import io.ipfs.api.MerkleNode;
import io.ipfs.api.NamedStreamable;
import io.ipfs.multihash.Multihash;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class IPFSService {

    private final IPFS ipfs;

    public IPFSService() {
        this.ipfs = new IPFS("/ip4/159.75.85.67/tcp/5001");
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
}