package com.vta.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiDetectionResponse {
    private List<DetectedObject> objects;
    private long processingTimeMs;
    private String modelVersion;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DetectedObject {
        private String label;
        private Double confidence;
        private Double x;
        private Double y;
        private Double width;
        private Double height;
        private String trackingId;
        private String plateNumber;
        private Double plateConfidence;
        private String brand;
        private String model;
        private Double brandConfidence;
        private Double speed;
        private String lane;
        private String direction;
        private Integer passengerCount;
    }
}
