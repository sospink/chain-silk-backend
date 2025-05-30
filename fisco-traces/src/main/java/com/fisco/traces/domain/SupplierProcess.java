package com.fisco.traces.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 工序匹配对象 supplier_process
 * 
 * @author fisco
 * @date 2025-05-29
 */
public class SupplierProcess extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 匹配编号 */
    private Long id;

    /** 供应商 */
    @Excel(name = "供应商")
    private String supplierName;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String process;

    /** 分配情况 */
    @Excel(name = "分配情况")
    private Integer isAssigned;

    /** 信誉积分 */
    @Excel(name = "信誉积分")
    private BigDecimal reputation;

    /** 违约次数 */
    @Excel(name = "违约次数")
    private Long breachCount;

    /** 生产周期 */
    @Excel(name = "生产周期")
    private Long productionCycle;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSupplierName(String supplierName) 
    {
        this.supplierName = supplierName;
    }

    public String getSupplierName() 
    {
        return supplierName;
    }
    public void setProcess(String process) 
    {
        this.process = process;
    }

    public String getProcess() 
    {
        return process;
    }
    public void setIsAssigned(Integer isAssigned) 
    {
        this.isAssigned = isAssigned;
    }

    public Integer getIsAssigned() 
    {
        return isAssigned;
    }
    public void setReputation(BigDecimal reputation) 
    {
        this.reputation = reputation;
    }

    public BigDecimal getReputation() 
    {
        return reputation;
    }
    public void setBreachCount(Long breachCount) 
    {
        this.breachCount = breachCount;
    }

    public Long getBreachCount() 
    {
        return breachCount;
    }
    public void setProductionCycle(Long productionCycle) 
    {
        this.productionCycle = productionCycle;
    }

    public Long getProductionCycle() 
    {
        return productionCycle;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("supplierName", getSupplierName())
            .append("process", getProcess())
            .append("isAssigned", getIsAssigned())
            .append("reputation", getReputation())
            .append("breachCount", getBreachCount())
            .append("productionCycle", getProductionCycle())
            .append("createTime", getCreateTime())
            .toString();
    }
}
