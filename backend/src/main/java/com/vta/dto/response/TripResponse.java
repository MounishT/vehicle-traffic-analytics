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
public class TripResponse {
    private Long id;
    private Long vehicleId;
    private String plateNumber;
    private Long cameraId;
    private String cameraName;
    private String driverName;
    private String source;
    private String destination;
    private Double distanceKm;
    private LocalDateTime startTime;
    private LocalDateTime expectedArrivalTime;
    private LocalDateTime actualArrivalTime;
    private Long durationMinutes;
    private Integer passengerCount;
    private String status;
    private Boolean isOnTime;
    private Boolean isLate;
    private Boolean isEarly;
}
