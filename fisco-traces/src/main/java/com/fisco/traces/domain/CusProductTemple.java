package com.fisco.traces.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 商品模版对象 cus_product_temple
 * 
 * @author fisco
 * @date 2025-06-13
 */
public class CusProductTemple
{
    private static final long serialVersionUID = 1L;

    /** 模板信息ID */
    private Integer id;

    /** 商品ID */
    @Excel(name = "商品ID")
    private String productId;

    /** 商品类型 */
    @Excel(name = "商品类型")
    private String styles;

    /** 商品颜色 */
    @Excel(name = "商品颜色")
    private String color;

    /** 商品尺寸 */
    @Excel(name = "商品尺寸")
    private String size;

    /** 商品库存 */
    @Excel(name = "商品库存")
    private Integer inventory;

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
    public void setStyles(String styles) 
    {
        this.styles = styles;
    }

    public String getStyles() 
    {
        return styles;
    }
    public void setColor(String color) 
    {
        this.color = color;
    }

    public String getColor() 
    {
        return color;
    }
    public void setSize(String size) 
    {
        this.size = size;
    }

    public String getSize() 
    {
        return size;
    }
    public void setInventory(Integer inventory) 
    {
        this.inventory = inventory;
    }

    public Integer getInventory() 
    {
        return inventory;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productId", getProductId())
            .append("styles", getStyles())
            .append("color", getColor())
            .append("size", getSize())
            .append("inventory", getInventory())
            .toString();
    }
}
