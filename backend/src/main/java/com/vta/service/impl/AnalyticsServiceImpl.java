package com.vta.service.impl;

import com.vta.dto.response.AnalyticsResponse;
import com.vta.repository.VehicleDetectionRepository;
import com.vta.service.interfaces.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl implements AnalyticsService {

    private final VehicleDetectionRepository detectionRepository;

    @Override
    public AnalyticsResponse getVehicleCountAnalytics(String period) {
        LocalDateTime since = switch (period) {
            case "weekly" -> LocalDateTime.now().minusWeeks(1);
            case "monthly" -> LocalDateTime.now().minusMonths(1);
            default -> LocalDateTime.now().minusDays(7);
        };
        List<Object[]> data = detectionRepository.dailyDetectionCount(since);
        List<AnalyticsResponse.ChartDataPoint> points = data.stream()
            .map(d -> AnalyticsResponse.ChartDataPoint.builder()
                .label(String.valueOf(d[0])).value(d[1]).build())
            .collect(Collectors.toList());
        return AnalyticsResponse.builder().vehicleCountTrend(points).build();
    }

    @Override
    public AnalyticsResponse getSpeedDistribution() {
        return AnalyticsResponse.builder().build();
    }

    @Override
    public AnalyticsResponse getTrafficDensity() {
        return AnalyticsResponse.builder().build();
    }

    @Override
    public AnalyticsResponse getPeakHours() {
        return AnalyticsResponse.builder().build();
    }
}
