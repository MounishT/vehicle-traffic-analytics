package com.vta.controller;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleDetectionResponse;
import com.vta.service.interfaces.VehicleDetectionService;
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

@RestController
@RequestMapping("/detections")
@RequiredArgsConstructor
@Tag(name = "Vehicle Detections", description = "Vehicle detection APIs")
public class VehicleDetectionController {

    private final VehicleDetectionService detectionService;

    @GetMapping
    @Operation(summary = "Get all detections (paginated)")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PagedResponse<VehicleDetectionResponse>> getAllDetections(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "detectedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        return ResponseEntity.ok(detectionService.getAllDetections(page, size, sortBy, sortDir));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get detection by ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<VehicleDetectionResponse> getDetectionById(@PathVariable Long id) {
        return ResponseEntity.ok(detectionService.getDetectionById(id));
    }

    @GetMapping("/vehicle/{vehicleId}")
    @Operation(summary = "Get detections by vehicle ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PagedResponse<VehicleDetectionResponse>> getDetectionsByVehicle(
            @PathVariable Long vehicleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(detectionService.getDetectionsByVehicleId(vehicleId, page, size));
    }

    @GetMapping("/camera/{cameraId}")
    @Operation(summary = "Get detections by camera ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PagedResponse<VehicleDetectionResponse>> getDetectionsByCamera(
            @PathVariable Long cameraId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(detectionService.getDetectionsByCameraId(cameraId, page, size));
    }
}
