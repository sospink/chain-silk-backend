package com.fisco.traces.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 商品信息对象 cus_product
 * 
 * @author fisco
 * @date 2025-06-09
 */
public class CusProduct extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 商品ID */
    private Integer id;

    /** 商品名称 */
    @Excel(name = "商品名称")
    private String name;

    /** 商品标题 */
    @Excel(name = "商品标题")
    private String title;

    /** 商品价格 */
    @Excel(name = "商品价格")
    private BigDecimal price;

    /** 库存数量 */
    @Excel(name = "库存数量")
    private Integer stockNum;

    /** 商品货号 */
    @Excel(name = "商品货号")
    private String productNumber;

    /** 尺码 */
    @Excel(name = "尺码")
    private String size;

    /** 是否加大码 */
    @Excel(name = "是否加大码")
    private Integer bigger;

    /** 材质 */
    @Excel(name = "材质")
    private String material;

    /** 产地 */
    @Excel(name = "产地")
    private String origin;

    /** 生产日期 */
    @Excel(name = "生产日期")
    private String productionDate;

    /** 工艺描述 */
    @Excel(name = "工艺描述")
    private String technology;

    /** 详情描述1 */
    @Excel(name = "详情描述1")
    private String content1;

    /** 详情描述2 */
    @Excel(name = "详情描述2")
    private String content2;

    /** 详情描述3 */
    @Excel(name = "详情描述3")
    private String content3;

    /** 艺术家姓名 */
    @Excel(name = "艺术家姓名")
    private String artistName;

    /** 艺术家头像URL */
    @Excel(name = "艺术家头像URL")
    private String artistImgUrl;

    /** 从艺时间（年） */
    @Excel(name = "从艺时间", readConverterExp = "年=")
    private Integer artistExperienceYears;

    /** 艺术家标签
 */
    @Excel(name = "艺术家标签")
    private String artistTags;

    /** 制作工时（小时） */
    @Excel(name = "制作工时", readConverterExp = "小=时")
    private Integer productionHours;

    /** 工序描述 */
    @Excel(name = "工序描述")
    private String productionProcesses;

    /** 模特展示视频URL */
    @Excel(name = "模特展示视频URL")
    private String modelUrl;

    /** 展示图URL */
    @Excel(name = "展示图URL")
    private String zhanshiUrl;

    /** 图片1URL */
    @Excel(name = "图片1URL")
    private String img1Url;

    /** 图片2URL */
    @Excel(name = "图片2URL")
    private String img2Url;

    /** 图片3URL */
    @Excel(name = "图片3URL")
    private String img3Url;

    /** 图片4URL */
    @Excel(name = "图片4URL")
    private String img4Url;

    /** 商品溯源ID */
    @Excel(name = "商品溯源ID")
    private String traceId;

    /** 版权信息ID */
    @Excel(name = "版权信息ID")
    private String copyrightId;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }
    public void setStockNum(Integer stockNum) 
    {
        this.stockNum = stockNum;
    }

    public Integer getStockNum() 
    {
        return stockNum;
    }
    public void setProductNumber(String productNumber) 
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber() 
    {
        return productNumber;
    }
    public void setSize(String size) 
    {
        this.size = size;
    }

    public String getSize() 
    {
        return size;
    }
    public void setBigger(Integer bigger) 
    {
        this.bigger = bigger;
    }

    public Integer getBigger() 
    {
        return bigger;
    }
    public void setMaterial(String material) 
    {
        this.material = material;
    }

    public String getMaterial() 
    {
        return material;
    }
    public void setOrigin(String origin) 
    {
        this.origin = origin;
    }

    public String getOrigin() 
    {
        return origin;
    }
    public void setProductionDate(String productionDate) 
    {
        this.productionDate = productionDate;
    }

    public String getProductionDate() 
    {
        return productionDate;
    }
    public void setTechnology(String technology) 
    {
        this.technology = technology;
    }

    public String getTechnology() 
    {
        return technology;
    }
    public void setContent1(String content1) 
    {
        this.content1 = content1;
    }

    public String getContent1() 
    {
        return content1;
    }
    public void setContent2(String content2) 
    {
        this.content2 = content2;
    }

    public String getContent2() 
    {
        return content2;
    }
    public void setContent3(String content3) 
    {
        this.content3 = content3;
    }

    public String getContent3() 
    {
        return content3;
    }
    public void setArtistName(String artistName) 
    {
        this.artistName = artistName;
    }

    public String getArtistName() 
    {
        return artistName;
    }
    public void setArtistImgUrl(String artistImgUrl) 
    {
        this.artistImgUrl = artistImgUrl;
    }

    public String getArtistImgUrl() 
    {
        return artistImgUrl;
    }
    public void setArtistExperienceYears(Integer artistExperienceYears) 
    {
        this.artistExperienceYears = artistExperienceYears;
    }

    public Integer getArtistExperienceYears() 
    {
        return artistExperienceYears;
    }
    public void setArtistTags(String artistTags) 
    {
        this.artistTags = artistTags;
    }

    public String getArtistTags() 
    {
        return artistTags;
    }
    public void setProductionHours(Integer productionHours) 
    {
        this.productionHours = productionHours;
    }

    public Integer getProductionHours() 
    {
        return productionHours;
    }
    public void setProductionProcesses(String productionProcesses) 
    {
        this.productionProcesses = productionProcesses;
    }

    public String getProductionProcesses() 
    {
        return productionProcesses;
    }
    public void setModelUrl(String modelUrl) 
    {
        this.modelUrl = modelUrl;
    }

    public String getModelUrl() 
    {
        return modelUrl;
    }
    public void setZhanshiUrl(String zhanshiUrl) 
    {
        this.zhanshiUrl = zhanshiUrl;
    }

    public String getZhanshiUrl() 
    {
        return zhanshiUrl;
    }
    public void setImg1Url(String img1Url) 
    {
        this.img1Url = img1Url;
    }

    public String getImg1Url() 
    {
        return img1Url;
    }
    public void setImg2Url(String img2Url) 
    {
        this.img2Url = img2Url;
    }

    public String getImg2Url() 
    {
        return img2Url;
    }
    public void setImg3Url(String img3Url) 
    {
        this.img3Url = img3Url;
    }

    public String getImg3Url() 
    {
        return img3Url;
    }
    public void setImg4Url(String img4Url) 
    {
        this.img4Url = img4Url;
    }

    public String getImg4Url() 
    {
        return img4Url;
    }
    public void setTraceId(String traceId) 
    {
        this.traceId = traceId;
    }

    public String getTraceId() 
    {
        return traceId;
    }
    public void setCopyrightId(String copyrightId) 
    {
        this.copyrightId = copyrightId;
    }

    public String getCopyrightId() 
    {
        return copyrightId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("title", getTitle())
            .append("price", getPrice())
            .append("stockNum", getStockNum())
            .append("productNumber", getProductNumber())
            .append("size", getSize())
            .append("bigger", getBigger())
            .append("material", getMaterial())
            .append("origin", getOrigin())
            .append("productionDate", getProductionDate())
            .append("technology", getTechnology())
            .append("content1", getContent1())
            .append("content2", getContent2())
            .append("content3", getContent3())
            .append("artistName", getArtistName())
            .append("artistImgUrl", getArtistImgUrl())
            .append("artistExperienceYears", getArtistExperienceYears())
            .append("artistTags", getArtistTags())
            .append("productionHours", getProductionHours())
            .append("productionProcesses", getProductionProcesses())
            .append("modelUrl", getModelUrl())
            .append("zhanshiUrl", getZhanshiUrl())
            .append("img1Url", getImg1Url())
            .append("img2Url", getImg2Url())
            .append("img3Url", getImg3Url())
            .append("img4Url", getImg4Url())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("traceId", getTraceId())
            .append("copyrightId", getCopyrightId())
            .toString();
    }
}
