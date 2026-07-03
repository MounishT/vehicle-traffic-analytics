package com.vta.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TripRequest {
    private Long vehicleId;
    private Long cameraId;
    private String driverName;

    @NotBlank(message = "Source is required")
    private String source;

    @NotBlank(message = "Destination is required")
    private String destination;

    private Double distanceKm;
    private LocalDateTime startTime;
    private LocalDateTime expectedArrivalTime;
    private Integer passengerCount;
}
