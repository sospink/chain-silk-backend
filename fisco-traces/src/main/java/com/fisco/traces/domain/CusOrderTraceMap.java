package com.fisco.traces.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 订单溯源关系对象 cus_order_trace_map
 * 
 * @author fisco
 * @date 2025-06-30
 */
public class CusOrderTraceMap extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单溯源关系ID */
    private Integer id;

    /** 订单ID */
    @Excel(name = "订单ID")
    private String orderId;

    /** 溯源ID */
    @Excel(name = "溯源ID")
    private String traceId;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }
    public void setTraceId(String traceId) 
    {
        this.traceId = traceId;
    }

    public String getTraceId() 
    {
        return traceId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("traceId", getTraceId())
            .toString();
    }
}
