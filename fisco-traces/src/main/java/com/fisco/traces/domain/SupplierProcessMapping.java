package com.fisco.traces.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * spmapping对象 supplier_process_mapping
 * 
 * @author fisco
 * @date 2025-05-26
 */
public class SupplierProcessMapping extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 供应商与流程映射关系唯一标识 */
    private String mappingId;

    /** 供应商唯一标识 */
    @Excel(name = "供应商唯一标识")
    private String supplierId;

    /** 工序唯一标识 */
    @Excel(name = "工序唯一标识")
    private String processId;

    /** 供应商是否已分配该工序 */
    @Excel(name = "供应商是否已分配该工序")
    private Integer isAssigned;

    /** 供应商分配该工序的时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "供应商分配该工序的时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date assignTime;

    public void setMappingId(String mappingId) 
    {
        this.mappingId = mappingId;
    }

    public String getMappingId() 
    {
        return mappingId;
    }
    public void setSupplierId(String supplierId) 
    {
        this.supplierId = supplierId;
    }

    public String getSupplierId() 
    {
        return supplierId;
    }
    public void setProcessId(String processId) 
    {
        this.processId = processId;
    }

    public String getProcessId() 
    {
        return processId;
    }
    public void setIsAssigned(Integer isAssigned) 
    {
        this.isAssigned = isAssigned;
    }

    public Integer getIsAssigned() 
    {
        return isAssigned;
    }
    public void setAssignTime(Date assignTime) 
    {
        this.assignTime = assignTime;
    }

    public Date getAssignTime() 
    {
        return assignTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("mappingId", getMappingId())
            .append("supplierId", getSupplierId())
            .append("processId", getProcessId())
            .append("isAssigned", getIsAssigned())
            .append("assignTime", getAssignTime())
            .toString();
    }
}
