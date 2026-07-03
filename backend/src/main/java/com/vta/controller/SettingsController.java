package com.vta.controller;

import com.vta.dto.request.SettingsRequest;
import com.vta.dto.response.SettingsResponse;
import com.vta.security.CurrentUser;
import com.vta.security.UserPrincipal;
import com.vta.service.interfaces.SettingsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/settings")
@RequiredArgsConstructor
@Tag(name = "System Settings", description = "System configuration APIs")
public class SettingsController {

    private final SettingsService settingsService;

    @GetMapping
    @Operation(summary = "Get all system settings")
    @PreAuthorize("hasAuthority('MANAGE_SETTINGS')")
    public ResponseEntity<SettingsResponse> getAllSettings() {
        return ResponseEntity.ok(settingsService.getAllSettings());
    }

    @GetMapping("/{key}")
    @Operation(summary = "Get setting by key")
    @PreAuthorize("hasAuthority('MANAGE_SETTINGS')")
    public ResponseEntity<Object> getSetting(@PathVariable String key) {
        return ResponseEntity.ok(settingsService.getSetting(key));
    }

    @PutMapping
    @Operation(summary = "Update system settings")
    @PreAuthorize("hasAuthority('MANAGE_SETTINGS')")
    public ResponseEntity<Void> updateSettings(@RequestBody SettingsRequest request,
                                                @CurrentUser UserPrincipal currentUser) {
        settingsService.updateSettings(request.getSettings(), currentUser.getId());
        return ResponseEntity.ok().build();
    }
}
