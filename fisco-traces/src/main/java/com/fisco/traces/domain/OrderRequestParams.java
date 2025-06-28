package com.fisco.traces.domain;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestParams {
    // 商品ID
    private Integer productId;

    // 购买数量
    private Integer quality;

    // 价格
    private BigDecimal price;

    // 零售商
    private String retailer;

    // 模板请求数据
    private ProductTemParams productTemParams;

    // 专业定制请求数据
    private ProductCustomizedParams productCustomizedParams;

}
