package com.fisco.traces.domain.customized;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 订单溯源对象 cus_order_trace
 * 
 * @author fisco
 * @date 2025-05-27
 */
public class CusOrderTrace extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 溯源ID */
    private Integer id;

    /** 订单ID */
    @Excel(name = "订单ID")
    private Integer orderId;

    /** 蚕丝来源（如：浙江湖州） */
    @Excel(name = "蚕丝来源", readConverterExp = "如=：浙江湖州")
    private String materialSource;

    /** 生产工厂（如：苏州丝绸厂） */
    @Excel(name = "生产工厂", readConverterExp = "如=：苏州丝绸厂")
    private String factory;

    /** 主工艺师（如：张大师） */
    @Excel(name = "主工艺师", readConverterExp = "如=：张大师")
    private String craftsman;

    /** 质量认证（如：ISO9001） */
    @Excel(name = "质量认证", readConverterExp = "如=：ISO9001")
    private String qualityCert;

    /** 区块哈希（上链后生成） */
    @Excel(name = "区块哈希", readConverterExp = "上=链后生成")
    private String blockchainHash;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setOrderId(Integer orderId) 
    {
        this.orderId = orderId;
    }

    public Integer getOrderId() 
    {
        return orderId;
    }
    public void setMaterialSource(String materialSource) 
    {
        this.materialSource = materialSource;
    }

    public String getMaterialSource() 
    {
        return materialSource;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setCraftsman(String craftsman) 
    {
        this.craftsman = craftsman;
    }

    public String getCraftsman() 
    {
        return craftsman;
    }
    public void setQualityCert(String qualityCert) 
    {
        this.qualityCert = qualityCert;
    }

    public String getQualityCert() 
    {
        return qualityCert;
    }
    public void setBlockchainHash(String blockchainHash) 
    {
        this.blockchainHash = blockchainHash;
    }

    public String getBlockchainHash() 
    {
        return blockchainHash;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("materialSource", getMaterialSource())
            .append("factory", getFactory())
            .append("craftsman", getCraftsman())
            .append("qualityCert", getQualityCert())
            .append("blockchainHash", getBlockchainHash())
            .append("createTime", getCreateTime())
            .toString();
    }
}
