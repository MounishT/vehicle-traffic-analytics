package com.vta.dto.request;

import com.vta.enums.AlertType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlertRequest {
    private AlertType type;
    private String severity;
    private String message;
    private Long vehicleId;
    private Long cameraId;
    private Long detectionId;
    private LocalDateTime occurredAt;
}
