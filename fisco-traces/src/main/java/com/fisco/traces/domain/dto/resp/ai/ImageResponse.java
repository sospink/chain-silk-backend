package com.fisco.traces.domain.dto.resp.ai;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ImageResponse {
    @JsonProperty("request_id")
    private String requestId;
    
    private Output output;
    
    private Usage usage;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Output {
        @JsonProperty("task_id")
        private String taskId;
        
        @JsonProperty("task_status")
        private String taskStatus;
        
        private Result[] results;
        
        @JsonProperty("task_metrics")
        private TaskMetrics taskMetrics;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Usage {
        @JsonProperty("image_count")
        private Integer imageCount;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TaskMetrics {
        @JsonProperty("TOTAL")
        private Integer total;

        @JsonProperty("SUCCEEDED")
        private Integer succeeded;

        @JsonProperty("FAILED")
        private Integer failed;
    }
}
