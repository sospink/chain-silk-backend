package com.fisco.traces.domain.customized;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 定制订单对象 cus_order
 * 
 * @author fisco
 * @date 2025-05-27
 */
public class CusOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private Integer id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 材质ID */
    @Excel(name = "材质ID")
    private Integer materialId;

    /** 织造方式ID */
    @Excel(name = "织造方式ID")
    private Integer weavingId;

    /** 图案ID */
    @Excel(name = "图案ID")
    private Integer patternId;

    /** 标准尺寸ID */
    @Excel(name = "标准尺寸ID")
    private Integer sizeId;

    /** 工艺ID */
    @Excel(name = "工艺ID")
    private Integer craftId;

    /** 自定义图案 */
    @Excel(name = "自定义图案")
    private String customPatternUrl;

    /** 自定义长度（cm，s */
    @Excel(name = "自定义长度", readConverterExp = "自定义长度（cm，s")
    private BigDecimal customLength;

    /** 自定义宽度 */
    @Excel(name = "自定义宽度")
    private BigDecimal customWidth;

    /** 订单总价 */
    @Excel(name = "订单总价")
    private BigDecimal totalPrice;

    /** 订单状态（待支付/已支付/生产中/已完成） */
    @Excel(name = "订单状态", readConverterExp = "待=支付/已支付/生产中/已完成")
    private String status;

    /** 支付时间（status=已支付时更新） */
    @Excel(name = "支付时间", readConverterExp = "status=已支付时更新")
    private Date paymentTime;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setUserId(Integer userId) 
    {
        this.userId = userId;
    }

    public Integer getUserId() 
    {
        return userId;
    }
    public void setMaterialId(Integer materialId) 
    {
        this.materialId = materialId;
    }

    public Integer getMaterialId() 
    {
        return materialId;
    }
    public void setWeavingId(Integer weavingId) 
    {
        this.weavingId = weavingId;
    }

    public Integer getWeavingId() 
    {
        return weavingId;
    }
    public void setPatternId(Integer patternId) 
    {
        this.patternId = patternId;
    }

    public Integer getPatternId() 
    {
        return patternId;
    }
    public void setSizeId(Integer sizeId) 
    {
        this.sizeId = sizeId;
    }

    public Integer getSizeId() 
    {
        return sizeId;
    }
    public void setCraftId(Integer craftId) 
    {
        this.craftId = craftId;
    }

    public Integer getCraftId() 
    {
        return craftId;
    }
    public void setCustomPatternUrl(String customPatternUrl) 
    {
        this.customPatternUrl = customPatternUrl;
    }

    public String getCustomPatternUrl() 
    {
        return customPatternUrl;
    }
    public void setCustomLength(BigDecimal customLength) 
    {
        this.customLength = customLength;
    }

    public BigDecimal getCustomLength() 
    {
        return customLength;
    }
    public void setCustomWidth(BigDecimal customWidth) 
    {
        this.customWidth = customWidth;
    }

    public BigDecimal getCustomWidth() 
    {
        return customWidth;
    }
    public void setTotalPrice(BigDecimal totalPrice) 
    {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice() 
    {
        return totalPrice;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setPaymentTime(Date paymentTime) 
    {
        this.paymentTime = paymentTime;
    }

    public Date getPaymentTime() 
    {
        return paymentTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("materialId", getMaterialId())
            .append("weavingId", getWeavingId())
            .append("patternId", getPatternId())
            .append("sizeId", getSizeId())
            .append("craftId", getCraftId())
            .append("customPatternUrl", getCustomPatternUrl())
            .append("customLength", getCustomLength())
            .append("customWidth", getCustomWidth())
            .append("totalPrice", getTotalPrice())
            .append("status", getStatus())
            .append("paymentTime", getPaymentTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
