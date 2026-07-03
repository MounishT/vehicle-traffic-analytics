package com.vta.service.impl;

import com.vta.entity.SystemSettings;
import com.vta.repository.SystemSettingsRepository;
import com.vta.dto.response.SettingsResponse;
import com.vta.service.interfaces.SettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SettingsServiceImpl implements SettingsService {

    private final SystemSettingsRepository settingsRepository;

    @Override
    public SettingsResponse getAllSettings() {
        Map<String, Object> settingsMap = new HashMap<>();
        settingsRepository.findAll().forEach(s ->
            settingsMap.put(s.getSettingKey(), convertValue(s.getSettingValue(), s.getType())));
        return SettingsResponse.builder().settings(settingsMap).build();
    }

    @Override
    public Object getSetting(String key) {
        return settingsRepository.findBySettingKey(key)
            .map(s -> convertValue(s.getSettingValue(), s.getType()))
            .orElse(null);
    }

    @Override
    @Transactional
    public void updateSettings(Map<String, String> settings, Long userId) {
        settings.forEach((key, value) -> {
            SystemSettings setting = settingsRepository.findBySettingKey(key)
                .orElse(SystemSettings.builder().settingKey(key).type("string").build());
            setting.setSettingValue(value);
            setting.setUpdatedAt(LocalDateTime.now());
            settingsRepository.save(setting);
        });
    }

    private Object convertValue(String value, String type) {
        if (value == null) return null;
        return switch (type != null ? type : "string") {
            case "number" -> {
                try { yield Long.parseLong(value); }
                catch (NumberFormatException e) { yield Double.parseDouble(value); }
            }
            case "boolean" -> Boolean.parseBoolean(value);
            default -> value;
        };
    }
}
