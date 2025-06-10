package com.fisco.traces.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 加工过程管理对象 cus_process_report
 * 
 * @author fisco
 * @date 2025-06-10
 */
public class CusProcessReport extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 报表ID */
    private Integer id;

    /** 订单ID */
    @Excel(name = "订单ID")
    private String orderId;

    /** 操作员 */
    @Excel(name = "操作员")
    private String operator;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String processName;

    /** 工序描述 */
    @Excel(name = "工序描述")
    private String processDesc;

    /** 工序状态 */
    @Excel(name = "工序状态")
    private String status;

    /** 加工过程 */
    @Excel(name = "加工过程")
    private String imageUrl;

    /** 完成时间 */
    @Excel(name = "完成时间")
    private String overTime;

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
    public void setOperator(String operator) 
    {
        this.operator = operator;
    }

    public String getOperator() 
    {
        return operator;
    }
    public void setProcessName(String processName) 
    {
        this.processName = processName;
    }

    public String getProcessName() 
    {
        return processName;
    }
    public void setProcessDesc(String processDesc) 
    {
        this.processDesc = processDesc;
    }

    public String getProcessDesc() 
    {
        return processDesc;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setImageUrl(String imageUrl) 
    {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() 
    {
        return imageUrl;
    }
    public void setOverTime(String overTime) 
    {
        this.overTime = overTime;
    }

    public String getOverTime() 
    {
        return overTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("operator", getOperator())
            .append("processName", getProcessName())
            .append("processDesc", getProcessDesc())
            .append("status", getStatus())
            .append("imageUrl", getImageUrl())
            .append("overTime", getOverTime())
            .toString();
    }
}
