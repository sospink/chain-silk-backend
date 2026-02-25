package com.fisco.traces.domain.nft;

import java.math.BigDecimal;
import java.util.Date;

/**
 * NFT艺术品实体类
 * 对应数据库表 nft_artwork
 */
public class NftArtwork {
    
    /**
     * NFT艺术品ID（主键，作为合约tokenId）
     */
    private String id;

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
     * 排名
     */
    private Integer ranking;

    /**
     * 创作者地址（用户地址）
     */
    private String creatorAddress;

    /**
     * NFT图片URL
     */
    private String imageUrl;

    /**
     * 交易哈希值（合约返回）
     */
    private String transactionHash;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 状态（0=未上链，1=已上链，2=上链失败）
     */
    private Integer status;

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public Integer getRanking() {
        return ranking;
    }

    public void setRanking(Integer ranking) {
        this.ranking = ranking;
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

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
