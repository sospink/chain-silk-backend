package com.fisco.traces.domain.customized;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 工序信息对象 cus_process
 * 
 * @author fisco
 * @date 2025-05-29
 */
public class CusProcess extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 工序唯一标识 */
    private String processId;

    /** 工序唯一标识 */
    private String orderId;

    /** 供应商名称 */
    private String supplier;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String processName;

    /** 工序详细描述 */
    @Excel(name = "工序详细描述")
    private String description;

    /** 预计时长 */
    @Excel(name = "预计时长")
    private String duration;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date overTime;

    /** 合约地址 */
    @Excel(name = "合约地址")
    private String contractAddress;

    public void setProcessId(String processId) 
    {
        this.processId = processId;
    }

    public String getProcessId() 
    {
        return processId;
    }
    public void setProcessName(String processName) 
    {
        this.processName = processName;
    }

    public String getProcessName() 
    {
        return processName;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setDuration(String duration) 
    {
        this.duration = duration;
    }

    public String getDuration() 
    {
        return duration;
    }
    public void setStartTime(Date startTime) 
    {
        this.startTime = startTime;
    }

    public Date getStartTime() 
    {
        return startTime;
    }
    public void setOverTime(Date overTime) 
    {
        this.overTime = overTime;
    }
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }

    public Date getOverTime()
    {
        return overTime;
    }
    public void setContractAddress(String contractAddress) 
    {
        this.contractAddress = contractAddress;
    }

    public String getContractAddress() 
    {
        return contractAddress;
    }


    public void setSupplier(String supplier)
    {
        this.supplier = supplier;
    }

    public String  getSupplier()
    {
        return supplier;
    }
    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("processId", getProcessId())
            .append("orderId", getOrderId())
            .append("supplier", getOrderId())
            .append("processName", getProcessName())
            .append("description", getDescription())
            .append("duration", getDuration())
            .append("startTime", getStartTime())
            .append("overTime", getOverTime())
            .append("contractAddress", getContractAddress())
            .toString();
    }
}
