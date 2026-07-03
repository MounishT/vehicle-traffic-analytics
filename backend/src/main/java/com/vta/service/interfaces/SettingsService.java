package com.vta.service.interfaces;

import com.vta.dto.response.SettingsResponse;

import java.util.Map;

public interface SettingsService {
    SettingsResponse getAllSettings();
    Object getSetting(String key);
    void updateSettings(Map<String, String> settings, Long userId);
}
