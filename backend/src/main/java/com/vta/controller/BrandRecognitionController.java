package com.vta.controller;

import com.vta.dto.response.BrandRecognitionResponse;
import com.vta.service.interfaces.BrandRecognitionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/brands")
@RequiredArgsConstructor
@Tag(name = "Brand Recognition", description = "Vehicle brand recognition APIs")
public class BrandRecognitionController {

    private final BrandRecognitionService brandRecognitionService;

    @GetMapping("/detection/{detectionId}")
    @Operation(summary = "Get brand info by detection ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<BrandRecognitionResponse> getBrandByDetectionId(@PathVariable Long detectionId) {
        return ResponseEntity.ok(brandRecognitionService.getBrandByDetectionId(detectionId));
    }
}
