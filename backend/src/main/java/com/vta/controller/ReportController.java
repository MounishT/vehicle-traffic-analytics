package com.vta.controller;

import com.vta.dto.request.ReportRequest;
import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.ReportResponse;
import com.vta.security.CurrentUser;
import com.vta.security.UserPrincipal;
import com.vta.service.interfaces.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
@Tag(name = "Reports", description = "Report generation and management APIs")
@PreAuthorize("hasAuthority('MANAGE_REPORTS')")
public class ReportController {

    private final ReportService reportService;

    @GetMapping
    @Operation(summary = "Get all reports (paginated)")
    public ResponseEntity<PagedResponse<ReportResponse>> getAllReports(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "generatedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        return ResponseEntity.ok(reportService.getAllReports(page, size, sortBy, sortDir));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get report by ID")
    public ResponseEntity<ReportResponse> getReportById(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.getReportById(id));
    }

    @PostMapping("/generate")
    @Operation(summary = "Generate a new report")
    public ResponseEntity<ReportResponse> generateReport(@Valid @RequestBody ReportRequest request,
                                                          @CurrentUser UserPrincipal currentUser) {
        return ResponseEntity.ok(reportService.generateReport(request, currentUser.getId()));
    }

    @GetMapping("/{id}/download")
    @Operation(summary = "Download report file")
    public ResponseEntity<Resource> downloadReport(@PathVariable Long id) {
        ReportResponse report = reportService.getReportById(id);
        byte[] data = reportService.downloadReport(id);

        ByteArrayResource resource = new ByteArrayResource(data);

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + report.getName() + "\"");

        return ResponseEntity.ok()
            .headers(headers)
            .contentLength(data.length)
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(resource);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete report")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        reportService.deleteReport(id);
        return ResponseEntity.noContent().build();
    }
}
