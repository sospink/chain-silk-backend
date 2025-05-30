package com.fisco.traces.domain.customized;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 织造工艺对象 cus_weaving
 * 
 * @author fisco
 * @date 2025-05-27
 */
public class CusWeaving extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 织造方式ID */
    private Integer id;

    /** 织造名称（如：平纹织） */
    @Excel(name = "织造名称", readConverterExp = "如=：平纹织")
    private String name;

    /** 织造描述 */
    @Excel(name = "织造描述")
    private String description;

    /** 附加费用（元） */
    @Excel(name = "附加费用", readConverterExp = "元=")
    private BigDecimal priceAdd;

    /** 工艺预览 */
    @Excel(name = "工艺预览")
    private String imageUrl;

    /** 复杂度 */
    @Excel(name = "复杂度")
    private String complexity;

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
    public void setComplexity(String complexity) 
    {
        this.complexity = complexity;
    }

    public String getComplexity() 
    {
        return complexity;
    }

    public String getImageUrl() {
        return imageUrl;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("description", getDescription())
            .append("priceAdd", getPriceAdd())
            .append("complexity", getComplexity())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("imageUrl", getImageUrl())
            .toString();
    }
}
