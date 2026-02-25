package com.fisco.traces.domain.dto.nft;

import java.math.BigDecimal;

/**
 * NFT艺术品创建请求DTO
 */
public class NftArtworkCreateReq {

    /**
     * NFT系列
     */
    private String series;

    /**
     * NFT名称
     */
    private String name;

    /**
     * NFT描述
     */
    private String description;

    /**
     * NFT价格
     */
    private BigDecimal price;

    /**
     * 当前库存量
     */
    private Integer stock;

    /**
     * 总库存量
     */
    private Integer totalStock;

    /**
     * 创作者地址（已废弃，改为从当前登录用户获取）
     * @deprecated 使用当前登录用户的 chainAddress
     */
    @Deprecated
    private String creatorAddress;

    /**
     * NFT图片URL
     */
    private String imageUrl;

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getTotalStock() {
        return totalStock;
    }

    public void setTotalStock(Integer totalStock) {
        this.totalStock = totalStock;
    }

    public String getCreatorAddress() {
        return creatorAddress;
    }

    public void setCreatorAddress(String creatorAddress) {
        this.creatorAddress = creatorAddress;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
