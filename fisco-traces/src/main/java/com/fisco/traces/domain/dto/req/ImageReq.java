package com.fisco.traces.domain.dto.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ImageReq {
    private String prompt;

    private String negative_prompt;

    private String style;

    private String size;

    private Integer seed;

    private Integer count;
}
