package com.vta.service.interfaces;

import com.vta.dto.response.AlertResponse;
import com.vta.dto.response.PagedResponse;

public interface AlertService {
    PagedResponse<AlertResponse> getAllAlerts(int page, int size, String sortBy, String sortDir, String search);
    AlertResponse getAlertById(Long id);
    AlertResponse acknowledgeAlert(Long id, Long userId);
    long getUnacknowledgedCount();
}
