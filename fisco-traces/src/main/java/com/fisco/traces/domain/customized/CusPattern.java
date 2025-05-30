package com.fisco.traces.domain.customized;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 图案模板对象 cus_pattern
 * 
 * @author fisco
 * @date 2025-05-27
 */
public class CusPattern extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 图案ID */
    private Integer id;

    /** 图案名称 */
    @Excel(name = "图案名称")
    private String name;

    /** 图案类型 */
    @Excel(name = "图案类型")
    private String type;

    /** 图案预览 */
    @Excel(name = "图案预览")
    private String imageUrl;

    /** 是否模板 */
    @Excel(name = "是否模板")
    private Integer isTemplate;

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
    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }
    public void setImageUrl(String imageUrl) 
    {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() 
    {
        return imageUrl;
    }
    public void setIsTemplate(Integer isTemplate) 
    {
        this.isTemplate = isTemplate;
    }

    public Integer getIsTemplate() 
    {
        return isTemplate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("type", getType())
            .append("imageUrl", getImageUrl())
            .append("isTemplate", getIsTemplate())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
