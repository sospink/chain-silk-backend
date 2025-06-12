package com.fisco.traces.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 订单通知对象 cus_order_notice
 * 
 * @author fisco
 * @date 2025-06-11
 */
public class CusOrderNotice extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单通知ID */
    private Integer id;

    /** 部门名称 */
    @Excel(name = "部门名称")
    private String dept;

    /** 订单数量 */
    @Excel(name = "订单数量")
    private Integer orderCount;

    /** 最新订单编号 */
    @Excel(name = "最新订单编号")
    private String orderNumber;

    /** 最新订单时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "最新订单时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderTime;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setDept(String dept) 
    {
        this.dept = dept;
    }

    public String getDept() 
    {
        return dept;
    }
    public void setOrderCount(Integer orderCount) 
    {
        this.orderCount = orderCount;
    }

    public Integer getOrderCount() 
    {
        return orderCount;
    }
    public void setOrderNumber(String orderNumber)
    {
        this.orderNumber = orderNumber;
    }

    public String getOrderNumber()
    {
        return orderNumber;
    }
    public void setOrderTime(Date orderTime) 
    {
        this.orderTime = orderTime;
    }

    public Date getOrderTime() 
    {
        return orderTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("dept", getDept())
            .append("orderCount", getOrderCount())
            .append("orderNumber", getOrderNumber())
            .append("orderTime", getOrderTime())
            .toString();
    }
}
