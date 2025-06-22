package com.fisco.traces.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 商品模板关系对象 cus_pt
 * 
 * @author fisco
 * @date 2025-06-22
 */
public class CusPt extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 商品和模板关系表ID */
    private Integer id;

    /** 商品ID */
    @Excel(name = "商品ID")
    private String productId;

    /** 模板ID */
    @Excel(name = "模板ID")
    private String templeId;

    /** 部门 */
    @Excel(name = "部门")
    private String dept;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setProductId(String productId) 
    {
        this.productId = productId;
    }

    public String getProductId() 
    {
        return productId;
    }
    public void setTempleId(String templeId)
    {
        this.templeId = templeId;
    }

    public String getTempleId()
    {
        return templeId;
    }
    public void setDept(String dept) 
    {
        this.dept = dept;
    }

    public String getDept() 
    {
        return dept;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productId", getProductId())
            .append("templeId", getTempleId())
            .append("dept", getDept())
            .toString();
    }
}
