package com.vta.controller;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleResponse;
import com.vta.service.interfaces.VehicleService;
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
@RequestMapping("/vehicles")
@RequiredArgsConstructor
@Tag(name = "Vehicles", description = "Vehicle management APIs")
public class VehicleController {

    private final VehicleService vehicleService;

    @GetMapping
    @Operation(summary = "Get all vehicles (paginated, searchable)")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PagedResponse<VehicleResponse>> getAllVehicles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "lastSeenAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(vehicleService.getAllVehicles(page, size, sortBy, sortDir, search));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get vehicle by ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<VehicleResponse> getVehicleById(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    @GetMapping("/plate/{plateNumber}")
    @Operation(summary = "Get vehicle by plate number")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<VehicleResponse> getVehicleByPlateNumber(@PathVariable String plateNumber) {
        return ResponseEntity.ok(vehicleService.getVehicleByPlateNumber(plateNumber));
    }

    @GetMapping("/search")
    @Operation(summary = "Search vehicles by query")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PagedResponse<VehicleResponse>> searchVehicles(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(vehicleService.searchVehicles(query, page, size));
    }

    @GetMapping("/brands")
    @Operation(summary = "Get all vehicle brands")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<String>> getAllBrands() {
        return ResponseEntity.ok(vehicleService.getAllBrands());
    }

    @GetMapping("/brands/{brand}/models")
    @Operation(summary = "Get models by brand")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<String>> getModelsByBrand(@PathVariable String brand) {
        return ResponseEntity.ok(vehicleService.getModelsByBrand(brand));
    }
}
