package com.vta.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {
    private VehicleStats vehicleStats;
    private TrafficStats trafficStats;
    private CameraStats cameraStats;
    private SpeedStats speedStats;
    private TripStats tripStats;
    private SystemHealth systemHealth;
    private List<ChartDataPoint> vehicleTypeDistribution;
    private List<ChartDataPoint> brandDistribution;
    private List<ChartDataPoint> dailyTraffic;
    private List<TopRoadData> topBusyRoads;
    private List<HeatmapPoint> trafficHeatmap;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VehicleStats {
        private long totalVehicles;
        private long cars;
        private long bikes;
        private long buses;
        private long trucks;
        private long emergencyVehicles;
        private long todayCount;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TrafficStats {
        private double averageSpeed;
        private double maxSpeed;
        private double trafficDensity;
        private long overspeedCount;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CameraStats {
        private long activeCameras;
        private long offlineCameras;
        private long totalCameras;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SpeedStats {
        private double averageSpeed;
        private double maxSpeed;
        private long overspeedCount;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TripStats {
        private long onTimeArrivals;
        private long lateArrivals;
        private long totalTrips;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SystemHealth {
        private String aiServiceStatus;
        private String backendStatus;
        private String databaseStatus;
        private double cpuUsage;
        private double memoryUsage;
        private double storageUsage;
        private double apiResponseTime;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChartDataPoint {
        private String label;
        private long value;
        private String color;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TopRoadData {
        private String roadName;
        private long vehicleCount;
        private double averageSpeed;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class HeatmapPoint {
        private double latitude;
        private double longitude;
        private double intensity;
        private String location;
    }
}
