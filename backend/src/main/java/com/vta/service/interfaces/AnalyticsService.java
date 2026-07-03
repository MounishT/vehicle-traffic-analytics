package com.vta.service.interfaces;

import com.vta.dto.response.AnalyticsResponse;

public interface AnalyticsService {
    AnalyticsResponse getVehicleCountAnalytics(String period);
    AnalyticsResponse getSpeedDistribution();
    AnalyticsResponse getTrafficDensity();
    AnalyticsResponse getPeakHours();
}
