package com.fisco.traces.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 区块链交易记录信息对象 cus_trans
 * 
 * @author fisco
 * @date 2025-06-11
 */
public class CusTrans extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 交易记录ID */
    private String id;

    /** 交易类型 */
    @Excel(name = "交易类型")
    private String type;

    /** 交易哈希 */
    @Excel(name = "交易哈希")
    private String transHash;

    /** 交易块高 */
    @Excel(name = "交易块高")
    private Integer transBlock;

    /** 交易状态 */
    @Excel(name = "交易状态")
    private String transStatus;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }
    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }
    public void setTransHash(String transHash) 
    {
        this.transHash = transHash;
    }

    public String getTransHash() 
    {
        return transHash;
    }
    public void setTransBlock(Integer transBlock) 
    {
        this.transBlock = transBlock;
    }

    public Integer getTransBlock() 
    {
        return transBlock;
    }
    public void setTransStatus(String transStatus) 
    {
        this.transStatus = transStatus;
    }

    public String getTransStatus() 
    {
        return transStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("type", getType())
            .append("transHash", getTransHash())
            .append("transBlock", getTransBlock())
            .append("transStatus", getTransStatus())
            .toString();
    }
}
