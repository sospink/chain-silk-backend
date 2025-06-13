package com.fisco.traces.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 版权详细对象 copyright_detail
 * 
 * @author fisco
 * @date 2025-06-13
 */
public class CopyrightDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 版权详细ID */
    private Integer id;

    /** 作家身份证 */
    @Excel(name = "作家身份证")
    private String idCard;

    /** 邮箱地址 */
    @Excel(name = "邮箱地址")
    private String email;

    /** 通讯地址 */
    @Excel(name = "通讯地址")
    private String address;

    /** 作品介绍 */
    @Excel(name = "作品介绍")
    private String workDesc;

    /** 作品附件 */
    @Excel(name = "作品附件")
    private byte[] workFile;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setIdCard(String idCard) 
    {
        this.idCard = idCard;
    }

    public String getIdCard() 
    {
        return idCard;
    }
    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getEmail() 
    {
        return email;
    }
    public void setAddress(String address) 
    {
        this.address = address;
    }

    public String getAddress() 
    {
        return address;
    }
    public void setWorkDesc(String workDesc) 
    {
        this.workDesc = workDesc;
    }

    public String getWorkDesc() 
    {
        return workDesc;
    }
    public void setWorkFile(byte[] workFile)
    {
        this.workFile = this.workFile;
    }

    public byte[] getWorkFile()
    {
        return workFile;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("idCard", getIdCard())
            .append("email", getEmail())
            .append("address", getAddress())
            .append("workDesc", getWorkDesc())
            .append("workFile", getWorkFile())
            .toString();
    }
}
