package com.fisco.traces.domain.dto.nft;

/**
 * NFT转移请求DTO
 */
public class NftTransferReq {

    /**
     * NFT艺术品ID（tokenId）
     */
    private String tokenId;

    /**
     * 接收者地址（从请求参数传入）
     */
    private String toAddress;

    public String getTokenId() {
        return tokenId;
    }

    public void setTokenId(String tokenId) {
        this.tokenId = tokenId;
    }

    public String getToAddress() {
        return toAddress;
    }

    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }
}
