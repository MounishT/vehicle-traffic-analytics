package com.vta.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CameraResponse {
    private Long id;
    private String name;
    private String location;
    private Double latitude;
    private Double longitude;
    private String type;
    private String url;
    private String status;
    private Integer speedLimit;
    private String direction;
    private Integer laneCount;
    private LocalDateTime lastHeartbeatAt;
    private Boolean isActive;
    private String rtspUrl;
    private String streamUrl;
}
