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
public class AnalyticsResponse {
    private List<ChartDataPoint> vehicleCountTrend;
    private List<ChartDataPoint> speedDistribution;
    private List<ChartDataPoint> trafficDensity;
    private List<ChartDataPoint> peakHours;
    private List<ChartDataPoint> vehicleTypeBreakdown;
    private List<ChartDataPoint> brandBreakdown;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChartDataPoint {
        private String label;
        private Object value;
        private String color;
    }
}
