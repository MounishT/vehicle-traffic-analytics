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
public class AlertResponse {
    private Long id;
    private String type;
    private String severity;
    private Long vehicleId;
    private String plateNumber;
    private Long cameraId;
    private String cameraName;
    private String message;
    private String details;
    private Boolean isAcknowledged;
    private String acknowledgedBy;
    private LocalDateTime acknowledgedAt;
    private LocalDateTime resolvedAt;
    private LocalDateTime occurredAt;
    private LocalDateTime createdAt;
}
