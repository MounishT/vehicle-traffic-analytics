package com.vta.dto.request;

import com.vta.enums.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleSearchRequest {
    private String plateNumber;
    private VehicleType type;
    private String brand;
    private String model;
    private String color;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private Long cameraId;
    private Long tripId;
    private String trackingId;
    private String query;
}
