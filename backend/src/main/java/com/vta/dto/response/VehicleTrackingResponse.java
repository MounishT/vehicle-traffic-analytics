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
public class VehicleTrackingResponse {
    private Long id;
    private Long vehicleId;
    private Long detectionId;
    private String trackingId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Long durationSeconds;
    private Double distanceMeters;
    private Double averageSpeed;
    private Double maximumSpeed;
    private String movementHistory;
    private Boolean isActive;
}
