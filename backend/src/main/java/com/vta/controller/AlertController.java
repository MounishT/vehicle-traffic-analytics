package com.vta.controller;

import com.vta.dto.response.AlertResponse;
import com.vta.dto.response.PagedResponse;
import com.vta.security.CurrentUser;
import com.vta.security.UserPrincipal;
import com.vta.service.interfaces.AlertService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alerts")
@RequiredArgsConstructor
@Tag(name = "Alerts", description = "Alert management APIs")
public class AlertController {

    private final AlertService alertService;

    @GetMapping
    @Operation(summary = "Get all alerts (paginated)")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PagedResponse<AlertResponse>> getAllAlerts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "occurredAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(alertService.getAllAlerts(page, size, sortBy, sortDir, search));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get alert by ID")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<AlertResponse> getAlertById(@PathVariable Long id) {
        return ResponseEntity.ok(alertService.getAlertById(id));
    }

    @PatchMapping("/{id}/acknowledge")
    @Operation(summary = "Acknowledge an alert")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<AlertResponse> acknowledgeAlert(@PathVariable Long id,
                                                           @CurrentUser UserPrincipal currentUser) {
        return ResponseEntity.ok(alertService.acknowledgeAlert(id, currentUser.getId()));
    }

    @GetMapping("/unacknowledged/count")
    @Operation(summary = "Get count of unacknowledged alerts")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Long> getUnacknowledgedCount() {
        return ResponseEntity.ok(alertService.getUnacknowledgedCount());
    }
}
