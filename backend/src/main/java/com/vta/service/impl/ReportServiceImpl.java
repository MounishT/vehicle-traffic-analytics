package com.vta.service.impl;

import com.vta.dto.request.ReportRequest;
import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.ReportResponse;
import com.vta.entity.Report;
import com.vta.exception.ResourceNotFoundException;
import com.vta.mapper.ReportMapper;
import com.vta.repository.ReportRepository;
import com.vta.repository.UserRepository;
import com.vta.service.interfaces.ReportExportService;
import com.vta.service.interfaces.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository;
    private final ReportMapper reportMapper;
    private final UserRepository userRepository;
    private final ReportExportService reportExportService;

    @Override
    public PagedResponse<ReportResponse> getAllReports(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Report> reports = reportRepository.findAll(pageable);
        List<ReportResponse> content = reports.getContent().stream().map(reportMapper::toResponse).collect(Collectors.toList());
        return PagedResponse.<ReportResponse>builder()
            .content(content).page(reports.getNumber()).size(reports.getSize())
            .totalElements(reports.getTotalElements()).totalPages(reports.getTotalPages())
            .first(reports.isFirst()).last(reports.isLast()).empty(reports.isEmpty()).build();
    }

    @Override
    public ReportResponse getReportById(Long id) {
        Report report = reportRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Report", "id", id));
        return reportMapper.toResponse(report);
    }

    @Override
    @Transactional
    public ReportResponse generateReport(ReportRequest request, Long userId) {
        Report report = Report.builder()
            .type(request.getType()).name(request.getName()).format(request.getFormat())
            .generatedBy(userRepository.findById(userId).orElse(null))
            .generatedAt(LocalDateTime.now()).status("GENERATED").build();
        report = reportRepository.save(report);
        return reportMapper.toResponse(report);
    }

    @Override
    @Transactional
    public void deleteReport(Long id) {
        Report report = reportRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Report", "id", id));
        report.setIsDeleted(true);
        reportRepository.save(report);
    }

    @Override
    public byte[] downloadReport(Long id) {
        Report report = reportRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Report", "id", id));
        return new byte[0];
    }
}
