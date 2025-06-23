package com.fisco.traces.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * orders对象 trace_orders
 * 
 * @author fisco
 * @date 2025-05-26
 */
public class TraceOrders extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单唯一标识 */
    private String orderId;

    private Long userId;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 产品颜色 */
    @Excel(name = "产品颜色")
    private String color;

    /** 产品尺寸 */
    @Excel(name = "产品尺寸")
    private String size;

    /** 材质 */
    @Excel(name = "材质")
    private String material;

    /** 工艺描述 */
    @Excel(name = "工艺描述")
    private String craft;

    /** 图案路径 */
    @Excel(name = "图案路径")
    private String pattern;

    /** 订单数量 */
    @Excel(name = "订单数量")
    private Long quantity;

    /** 产品价格 */
    @Excel(name = "产品价格")
    private BigDecimal productPrice;

    /** 合约地址 */
    @Excel(name = "合约地址")
    private String contractAddress;


    private String dept;

    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }
    public void setProductName(String productName) 
    {
        this.productName = productName;
    }

    public String getProductName() 
    {
        return productName;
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
    public void setMaterial(String material) 
    {
        this.material = material;
    }

    public String getMaterial() 
    {
        return material;
    }
    public void setCraft(String craft) 
    {
        this.craft = craft;
    }

    public String getCraft() 
    {
        return craft;
    }
    public void setPattern(String pattern) 
    {
        this.pattern = pattern;
    }

    public String getPattern() 
    {
        return pattern;
    }
    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
    }
    public void setProductPrice(BigDecimal productPrice) 
    {
        this.productPrice = productPrice;
    }

    public BigDecimal getProductPrice() 
    {
        return productPrice;
    }
    public void setContractAddress(String contractAddress) 
    {
        this.contractAddress = contractAddress;
    }

    public String getContractAddress() 
    {
        return contractAddress;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }


    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getDept(){
        return dept;
    }
    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("orderId", getOrderId())
            .append("userId", getUserId())
            .append("productName", getProductName())
            .append("color", getColor())
            .append("size", getSize())
            .append("material", getMaterial())
            .append("craft", getCraft())
            .append("pattern", getPattern())
            .append("quantity", getQuantity())
            .append("productPrice", getProductPrice())
            .append("contractAddress", getContractAddress())
            .append("createTime", getCreateTime())
            .append("dept", getDept())
            .toString();
    }
}
