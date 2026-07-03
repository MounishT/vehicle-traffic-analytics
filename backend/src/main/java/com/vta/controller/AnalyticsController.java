package com.vta.controller;

import com.vta.dto.response.AnalyticsResponse;
import com.vta.service.interfaces.AnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
@RequiredArgsConstructor
@Tag(name = "Analytics", description = "Analytics and data insights APIs")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/vehicle-count")
    @Operation(summary = "Get vehicle count analytics by period")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<AnalyticsResponse> getVehicleCountAnalytics(
            @RequestParam(defaultValue = "daily") String period) {
        return ResponseEntity.ok(analyticsService.getVehicleCountAnalytics(period));
    }

    @GetMapping("/speed-distribution")
    @Operation(summary = "Get speed distribution data")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<AnalyticsResponse> getSpeedDistribution() {
        return ResponseEntity.ok(analyticsService.getSpeedDistribution());
    }

    @GetMapping("/traffic-density")
    @Operation(summary = "Get traffic density data")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<AnalyticsResponse> getTrafficDensity() {
        return ResponseEntity.ok(analyticsService.getTrafficDensity());
    }

    @GetMapping("/peak-hours")
    @Operation(summary = "Get peak hour traffic data")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<AnalyticsResponse> getPeakHours() {
        return ResponseEntity.ok(analyticsService.getPeakHours());
    }
}
