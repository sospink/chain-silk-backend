package com.fisco.traces.domain;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductTemParams {

    // 是否定制
    private Integer isTemple;

    // 颜色
    private String color;

    // 尺寸
    private String size;
}
