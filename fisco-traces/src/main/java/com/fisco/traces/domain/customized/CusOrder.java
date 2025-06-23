package com.fisco.traces.domain.customized;

import java.math.BigDecimal;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * 定制订单对象 cus_order
 * 
 * @author fisco
 * @date 2025-05-27
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CusOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private Integer id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 材质ID */
    @Excel(name = "材质ID")
    private Integer materialId;

    /** 织造方式ID */
    @Excel(name = "织造方式ID")
    private Integer weavingId;

    /** 图案ID */
    @Excel(name = "图案ID")
    private Integer patternId;

    /** 标准尺寸ID */
    @Excel(name = "标准尺寸ID")
    private Integer sizeId;

    /** 工艺ID */
    @Excel(name = "工艺ID")
    private Integer craftId;

    /** 自定义图案 */
    @Excel(name = "自定义图案")
    private String customPatternUrl;

    /** 自定义长度（cm，s */
    @Excel(name = "自定义长度", readConverterExp = "自定义长度（cm，s")
    private BigDecimal customLength;

    /** 自定义宽度 */
    @Excel(name = "自定义宽度")
    private BigDecimal customWidth;

    /** 订单总价 */
    @Excel(name = "订单总价")
    private BigDecimal totalPrice;

    /** 订单状态（待支付/已支付/生产中/已完成） */
    @Excel(name = "订单状态", readConverterExp = "待支付/已支付/生产中/已完成")
    private String status;

    /** 支付时间（status=已支付时更新） */
    @Excel(name = "支付时间", readConverterExp = "status=已支付时更新")
    private Date paymentTime;

    private String dept;

}
