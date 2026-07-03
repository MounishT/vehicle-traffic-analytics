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
public class VehicleDetectionResponse {
    private Long id;
    private Long vehicleId;
    private String plateNumber;
    private String vehicleType;
    private String vehicleBrand;
    private String vehicleColor;
    private Long cameraId;
    private String cameraName;
    private String cameraLocation;
    private String trackingId;
    private Double confidence;
    private Double speed;
    private String lane;
    private String direction;
    private Double gpsLatitude;
    private Double gpsLongitude;
    private LocalDateTime detectedAt;
    private String imageUrl;
    private String plateImageUrl;
    private String plateNumber;
    private Double plateConfidence;
    private String boundingBox;
    private String status;
    private BrandInfo brandInfo;
    private PassengerInfo passengerInfo;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BrandInfo {
        private String brand;
        private String model;
        private Double confidence;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PassengerInfo {
        private int count;
        private double seatOccupancy;
        private int driverCount;
        private int frontPassengerCount;
        private int rearPassengerCount;
    }
}
