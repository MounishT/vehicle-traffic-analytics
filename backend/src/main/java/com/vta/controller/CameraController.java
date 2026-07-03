package com.vta.controller;

import com.vta.dto.request.CameraRequest;
import com.vta.dto.response.CameraResponse;
import com.vta.service.interfaces.CameraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cameras")
@RequiredArgsConstructor
@Tag(name = "Cameras", description = "Camera management APIs")
public class CameraController {

    private final CameraService cameraService;

    @GetMapping
    @Operation(summary = "Get all active cameras")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<CameraResponse>> getAllCameras() {
        return ResponseEntity.ok(cameraService.getAllCameras());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get camera by ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<CameraResponse> getCameraById(@PathVariable Long id) {
        return ResponseEntity.ok(cameraService.getCameraById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new camera")
    @PreAuthorize("hasAuthority('MANAGE_CAMERAS')")
    public ResponseEntity<CameraResponse> createCamera(@Valid @RequestBody CameraRequest request) {
        CameraResponse response = cameraService.createCamera(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update camera")
    @PreAuthorize("hasAuthority('MANAGE_CAMERAS')")
    public ResponseEntity<CameraResponse> updateCamera(@PathVariable Long id,
                                                        @Valid @RequestBody CameraRequest request) {
        return ResponseEntity.ok(cameraService.updateCamera(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete camera")
    @PreAuthorize("hasAuthority('MANAGE_CAMERAS')")
    public ResponseEntity<Void> deleteCamera(@PathVariable Long id) {
        cameraService.deleteCamera(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Toggle camera active status")
    @PreAuthorize("hasAuthority('MANAGE_CAMERAS')")
    public ResponseEntity<Void> toggleCameraStatus(@PathVariable Long id,
                                                    @RequestParam boolean active) {
        cameraService.toggleCameraStatus(id, active);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/health")
    @Operation(summary = "Get camera health status")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<CameraResponse> getCameraHealth(@PathVariable Long id) {
        return ResponseEntity.ok(cameraService.getCameraHealth(id));
    }
}
