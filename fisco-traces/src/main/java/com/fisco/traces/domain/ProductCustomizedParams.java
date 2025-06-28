package com.fisco.traces.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCustomizedParams {

    // 是否专业定制
    private Integer isCustomized;

    // 材料
    private String material;

    // 织造方式
    private String weavingName;

    // 图案
    private String pattern;

    //尺寸
    private String size;

    // 工艺
    private String craft;

}
