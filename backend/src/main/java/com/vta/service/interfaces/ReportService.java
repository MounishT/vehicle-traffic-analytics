package com.vta.service.interfaces;

import com.vta.dto.request.ReportRequest;
import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.ReportResponse;

public interface ReportService {
    PagedResponse<ReportResponse> getAllReports(int page, int size, String sortBy, String sortDir);
    ReportResponse getReportById(Long id);
    ReportResponse generateReport(ReportRequest request, Long userId);
    void deleteReport(Long id);
    byte[] downloadReport(Long id);
}
