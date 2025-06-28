package com.fisco.traces.domain;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fisco.common.annotation.Excel;
import com.fisco.common.core.domain.BaseEntity;

/**
 * orders对象 trace_orders
 * 
 * @author fisco
 * @date 2025-05-26
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TraceOrders extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单唯一标识 */
    private String orderId;

    private Long userId;
    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 产品颜色 */
    @Excel(name = "产品颜色")
    private String color;

    /** 产品尺寸 */
    @Excel(name = "产品尺寸")
    private String size;

    /** 材质 */
    @Excel(name = "材质")
    private String material;

    /** 工艺描述 */
    @Excel(name = "工艺描述")
    private String craft;

    /** 图案路径 */
    @Excel(name = "图案路径")
    private String pattern;

    /** 订单数量 */
    @Excel(name = "订单数量")
    private Integer quantity;

    /** 产品价格 */
    @Excel(name = "产品价格")
    private BigDecimal productPrice;

    /** 合约地址 */
    @Excel(name = "合约地址")
    private String contractAddress;

    private String dept;

    private String productImage;

    /** 织造方式 */
    private String weavingMethod;

    private String status;

}
