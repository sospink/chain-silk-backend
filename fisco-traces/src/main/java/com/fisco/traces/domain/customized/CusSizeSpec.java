package com.fisco.traces.domain.customized;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 尺寸管理对象 cus_size_spec
 * 
 * @author fisco
 * @date 2025-05-27
 */
public class CusSizeSpec extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 尺寸ID */
    private Integer id;

    /** 尺寸名称 */
    @Excel(name = "尺寸名称")
    private String name;

    /** 长度 */
    @Excel(name = "长度")
    private BigDecimal length;

    /** 宽度 */
    @Excel(name = "宽度")
    private BigDecimal width;

    /** 尺寸描述（如：适合1.8m床） */
    @Excel(name = "尺寸描述", readConverterExp = "如=：适合1.8m床")
    private String description;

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
    public void setLength(BigDecimal length) 
    {
        this.length = length;
    }

    public BigDecimal getLength() 
    {
        return length;
    }
    public void setWidth(BigDecimal width) 
    {
        this.width = width;
    }

    public BigDecimal getWidth() 
    {
        return width;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("length", getLength())
            .append("width", getWidth())
            .append("description", getDescription())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
