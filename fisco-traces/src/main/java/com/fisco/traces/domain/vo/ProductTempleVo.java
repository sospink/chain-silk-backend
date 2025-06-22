package com.fisco.traces.domain.vo;


import com.fisco.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductTempleVo {

    /** 商品ID */
    private Integer id;

    /** 商品名称 */
    @Excel(name = "商品名称")
    private String name;

    /** 商品标题 */
    @Excel(name = "商品标题")
    private String title;

    /** 商品价格 */
    @Excel(name = "商品价格")
    private BigDecimal price;

    /** 商品货号 */
    @Excel(name = "商品货号")
    private String productNumber;

    /** 商品类型 */
    @Excel(name = "商品类型")
    private String styles;

    /** 尺码 */
    @Excel(name = "尺码")
    private String[] size;

    /** 模特展示视频URL */
    @Excel(name = "模特展示视频URL")
    private String modelUrl;


    /** 商品颜色 */
    @Excel(name = "商品颜色")
    private String[] color;


}
