package com.fisco.traces.domain.customized;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 丝绸材质对象 cus_material
 * 
 * @author fisco
 * @date 2025-05-27
 */
public class CusMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 材质ID */
    private Integer id;

    /** 材质名称 */
    @Excel(name = "材质名称")
    private String name;

    /** 材质描述 */
    @Excel(name = "材质描述")
    private String description;

    /** 每米单价（元） */
    @Excel(name = "每米单价", readConverterExp = "元=")
    private BigDecimal pricePerM;

    /** 用户评分 */
    @Excel(name = "用户评分")
    private BigDecimal rating;

    /** 材质图 */
    @Excel(name = "材质图")
    private String imageUrl;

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
    public void setPricePerM(BigDecimal pricePerM) 
    {
        this.pricePerM = pricePerM;
    }

    public BigDecimal getPricePerM() 
    {
        return pricePerM;
    }
    public void setRating(BigDecimal rating) 
    {
        this.rating = rating;
    }

    public BigDecimal getRating() 
    {
        return rating;
    }
    public void setImageUrl(String imageUrl) 
    {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() 
    {
        return imageUrl;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("description", getDescription())
            .append("pricePerM", getPricePerM())
            .append("rating", getRating())
            .append("imageUrl", getImageUrl())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
