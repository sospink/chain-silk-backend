package com.fisco.traces.domain.customized;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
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
@Data
@NoArgsConstructor
@AllArgsConstructor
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

    private Integer rawStatus;
    private Integer weavingStatus;
    private Integer printStatus;
    private Integer seamStatus;
    private Integer packageStatus;

    // 溯源ID
    private String traceId;
}


