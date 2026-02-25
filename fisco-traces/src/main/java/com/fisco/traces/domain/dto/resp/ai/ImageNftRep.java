package com.fisco.traces.domain.dto.resp.ai;

import lombok.Data;

@Data
public class ImageNftRep {
    private String requestId;
    private String taskId;
    private Result[] url;
}
