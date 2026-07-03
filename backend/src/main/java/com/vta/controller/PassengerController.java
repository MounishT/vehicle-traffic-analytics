package com.vta.controller;

import com.vta.dto.response.PassengerResponse;
import com.vta.service.interfaces.PassengerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/passengers")
@RequiredArgsConstructor
@Tag(name = "Passengers", description = "Passenger detection APIs")
public class PassengerController {

    private final PassengerService passengerService;

    @GetMapping("/detection/{detectionId}")
    @Operation(summary = "Get passengers by detection ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<PassengerResponse>> getPassengersByDetectionId(@PathVariable Long detectionId) {
        return ResponseEntity.ok(passengerService.getPassengersByDetectionId(detectionId));
    }
}
