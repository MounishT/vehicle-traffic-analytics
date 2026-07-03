package com.vta.service.interfaces;

import com.vta.dto.response.AuditLogResponse;
import com.vta.dto.response.PagedResponse;

public interface AuditService {
    PagedResponse<AuditLogResponse> getAuditLogs(int page, int size, String sortBy, String sortDir, String search);
    void log(String action, String resource, Long resourceId, String details, String status);
}
