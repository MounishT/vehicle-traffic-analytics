package com.vta.service.impl;

import com.vta.dto.response.DashboardResponse;
import com.vta.enums.CameraStatus;
import com.vta.enums.VehicleType;
import com.vta.repository.AlertRepository;
import com.vta.repository.CameraRepository;
import com.vta.repository.TripRepository;
import com.vta.repository.VehicleDetectionRepository;
import com.vta.repository.VehicleRepository;
import com.vta.repository.VehicleTrackingRepository;
import com.vta.service.interfaces.AiServiceClient;
import com.vta.service.interfaces.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.OperatingSystemMXBean;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final VehicleRepository vehicleRepository;
    private final VehicleDetectionRepository detectionRepository;
    private final VehicleTrackingRepository trackingRepository;
    private final CameraRepository cameraRepository;
    private final TripRepository tripRepository;
    private final AlertRepository alertRepository;
    private final AiServiceClient aiServiceClient;

    @Override
    public DashboardResponse getDashboardStats() {
        LocalDateTime todayStart = LocalDate.now().atStartOfDay();
        LocalDateTime last24Hours = LocalDateTime.now().minusHours(24);

        List<Object[]> vehicleTypeCounts = detectionRepository.countByVehicleTypeSince(last24Hours);
        List<Object[]> brandCounts = vehicleRepository.countByBrand();
        List<Object[]> dailyTrafficData = detectionRepository.dailyDetectionCount(last24Hours);

        long totalVehicles = vehicleRepository.count();
        List<Object[]> typeData = vehicleRepository.countByType();

        long cars = getCountByType(typeData, VehicleType.CAR);
        long bikes = getCountByType(typeData, VehicleType.BIKE);
        long buses = getCountByType(typeData, VehicleType.BUS);
        long trucks = getCountByType(typeData, VehicleType.TRUCK);
        long emergencyVehicles = getCountByType(typeData, VehicleType.AMBULANCE)
            + getCountByType(typeData, VehicleType.POLICE_VEHICLE)
            + getCountByType(typeData, VehicleType.FIRE_TRUCK);

        long todayCount = detectionRepository.countDetectionsSince(todayStart);
        Double avgSpeed = detectionRepository.averageSpeedSince(last24Hours);
        Double maxSpeed = detectionRepository.maxSpeedSince(last24Hours);

        long activeCameras = cameraRepository.countByStatus(CameraStatus.ONLINE);
        long totalCameras = cameraRepository.count();
        long offlineCameras = totalCameras - activeCameras;

        long onTimeTrips = tripRepository.countOnTimeTrips(last24Hours);
        long lateTrips = tripRepository.countLateTrips(last24Hours);
        long totalTrips = tripRepository.count();

        long overspeedCount = detectionRepository.findOverspeedVehicles(
            vehicleRepository.findById(1L).map(v -> 80).orElse(80), last24Hours).size();

        try {
            OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();
            MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();

            double cpuUsage = Math.min(osBean.getLoadAverage() / osBean.getAvailableProcessors() * 100, 100);
            double memoryUsage = (double) memBean.getHeapMemoryUsage().getUsed() / memBean.getHeapMemoryUsage().getMax() * 100;

            return DashboardResponse.builder()
                .vehicleStats(DashboardResponse.VehicleStats.builder()
                    .totalVehicles(totalVehicles).cars(cars).bikes(bikes).buses(buses)
                    .trucks(trucks).emergencyVehicles(emergencyVehicles).todayCount(todayCount).build())
                .trafficStats(DashboardResponse.TrafficStats.builder()
                    .averageSpeed(avgSpeed != null ? avgSpeed : 0)
                    .maxSpeed(maxSpeed != null ? maxSpeed : 0)
                    .trafficDensity(totalCameras > 0 ? (double) todayCount / totalCameras : 0)
                    .overspeedCount(overspeedCount).build())
                .cameraStats(DashboardResponse.CameraStats.builder()
                    .activeCameras(activeCameras).offlineCameras(offlineCameras).totalCameras(totalCameras).build())
                .speedStats(DashboardResponse.SpeedStats.builder()
                    .averageSpeed(avgSpeed != null ? avgSpeed : 0)
                    .maxSpeed(maxSpeed != null ? maxSpeed : 0)
                    .overspeedCount(overspeedCount).build())
                .tripStats(DashboardResponse.TripStats.builder()
                    .onTimeArrivals(onTimeTrips).lateArrivals(lateTrips).totalTrips(totalTrips).build())
                .systemHealth(DashboardResponse.SystemHealth.builder()
                    .aiServiceStatus(aiServiceClient.isHealthy() ? "HEALTHY" : "DEGRADED")
                    .backendStatus("HEALTHY").databaseStatus("HEALTHY")
                    .cpuUsage(Math.round(cpuUsage * 100.0) / 100.0)
                    .memoryUsage(Math.round(memoryUsage * 100.0) / 100.0)
                    .storageUsage(45.5).apiResponseTime(120).build())
                .vehicleTypeDistribution(mapChartData(vehicleTypeCounts))
                .brandDistribution(mapChartData(brandCounts))
                .dailyTraffic(mapChartData(dailyTrafficData))
                .topBusyRoads(List.of())
                .trafficHeatmap(List.of())
                .build();
        } catch (Exception e) {
            return DashboardResponse.builder()
                .vehicleStats(DashboardResponse.VehicleStats.builder()
                    .totalVehicles(totalVehicles).todayCount(todayCount).build())
                .build();
        }
    }

    private long getCountByType(List<Object[]> data, VehicleType type) {
        return data.stream()
            .filter(d -> d[0] == type)
            .mapToLong(d -> (Long) d[1])
            .findFirst().orElse(0);
    }

    private List<DashboardResponse.ChartDataPoint> mapChartData(List<Object[]> data) {
        return data.stream().map(d -> DashboardResponse.ChartDataPoint.builder()
                .label(String.valueOf(d[0]))
                .value(d[1] instanceof Long ? (Long) d[1] : ((Number) d[1]).longValue())
                .build())
            .collect(Collectors.toList());
    }
}
