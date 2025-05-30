package com.fisco.traces.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 订单工序分配对象 cus_order_process
 * 
 * @author fisco
 * @date 2025-05-30
 */
public class CusOrderProcess extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 匹配编号 */
    private Long id;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String orderId;

    /** 工序分配 */
    @Excel(name = "工序分配")
    private String processAllocation;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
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
    public void setProcessAllocation(String processAllocation) 
    {
        this.processAllocation = processAllocation;
    }

    public String getProcessAllocation() 
    {
        return processAllocation;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("processAllocation", getProcessAllocation())
            .toString();
    }
}
