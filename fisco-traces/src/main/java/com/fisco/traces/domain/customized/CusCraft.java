package com.fisco.traces.domain.customized;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 工艺对象 cus_craft
 * 
 * @author fisco
 * @date 2025-05-27
 */
public class CusCraft extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 工艺ID */
    private Integer id;

    /** 工艺名称（如：数码印花） */
    @Excel(name = "工艺名称", readConverterExp = "如=：数码印花")
    private String name;

    /** 工艺描述 */
    @Excel(name = "工艺描述")
    private String description;

    /** 附加费用（元） */
    @Excel(name = "附加费用", readConverterExp = "元=")
    private BigDecimal priceAdd;

    /** 工期 */
    @Excel(name = "工期")
    private String duration;

    /** 工艺预览 */
    @Excel(name = "工艺预览")
    private String imageUrl;

    /** 工艺详细 */
    @Excel(name = "工艺详细")
    private String content;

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
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setPriceAdd(BigDecimal priceAdd) 
    {
        this.priceAdd = priceAdd;
    }

    public BigDecimal getPriceAdd() 
    {
        return priceAdd;
    }
    public void setDuration(String duration) 
    {
        this.duration = duration;
    }

    public String getDuration() 
    {
        return duration;
    }

    public String getImageUrl() {
        return imageUrl;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("description", getDescription())
            .append("priceAdd", getPriceAdd())
            .append("duration", getDuration())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("imageUrl", getImageUrl())
            .append("content", getContent())
            .toString();
    }
}
