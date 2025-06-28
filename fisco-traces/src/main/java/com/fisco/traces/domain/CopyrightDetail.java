package com.fisco.traces.domain;

import com.sun.jna.platform.unix.solaris.LibKstat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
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
@Data
@AllArgsConstructor
@NoArgsConstructor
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
    private String workFile;

}
