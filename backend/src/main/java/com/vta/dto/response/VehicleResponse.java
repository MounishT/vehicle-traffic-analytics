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
public class VehicleResponse {
    private Long id;
    private String plateNumber;
    private String type;
    private String brand;
    private String model;
    private String color;
    private Integer year;
    private String country;
    private String state;
    private Double confidence;
    private LocalDateTime firstSeenAt;
    private LocalDateTime lastSeenAt;
    private Long totalDetections;
    private String imageUrl;
    private Boolean isBlacklisted;
    private Boolean isUnauthorized;
}
