package com.vta.controller;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleTrackingResponse;
import com.vta.service.interfaces.VehicleTrackingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tracking")
@RequiredArgsConstructor
@Tag(name = "Vehicle Tracking", description = "Vehicle tracking APIs")
public class VehicleTrackingController {

    private final VehicleTrackingService trackingService;

    @GetMapping
    @Operation(summary = "Get all tracking records (paginated)")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PagedResponse<VehicleTrackingResponse>> getAllTrackings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "entryTime") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        return ResponseEntity.ok(trackingService.getAllTrackings(page, size, sortBy, sortDir));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get tracking record by ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<VehicleTrackingResponse> getTrackingById(@PathVariable Long id) {
        return ResponseEntity.ok(trackingService.getTrackingById(id));
    }

    @GetMapping("/tracking-id/{trackingId}")
    @Operation(summary = "Get tracking by tracking ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<VehicleTrackingResponse> getTrackingByTrackingId(@PathVariable String trackingId) {
        return ResponseEntity.ok(trackingService.getTrackingByTrackingId(trackingId));
    }

    @GetMapping("/active")
    @Operation(summary = "Get all active trackings")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<VehicleTrackingResponse>> getActiveTrackings() {
        return ResponseEntity.ok(trackingService.getActiveTrackings());
    }
}
