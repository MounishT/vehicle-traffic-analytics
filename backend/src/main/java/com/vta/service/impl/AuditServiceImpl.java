package com.vta.service.impl;

import com.vta.dto.response.AuditLogResponse;
import com.vta.dto.response.PagedResponse;
import com.vta.entity.AuditLog;
import com.vta.repository.AuditLogRepository;
import com.vta.service.interfaces.AuditService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository auditLogRepository;
    private final ObjectMapper objectMapper;

    @Override
    public PagedResponse<AuditLogResponse> getAuditLogs(int page, int size, String sortBy, String sortDir, String search) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<AuditLog> logs = auditLogRepository.findAll(pageable);

        List<AuditLogResponse> content = logs.getContent().stream()
            .map(log -> AuditLogResponse.builder()
                .id(log.getId())
                .username(log.getUser() != null ? log.getUser().getUsername() : "SYSTEM")
                .action(log.getAction())
                .resource(log.getResource())
                .resourceId(log.getResourceId())
                .details(log.getDetails())
                .ipAddress(log.getIpAddress())
                .userAgent(log.getUserAgent())
                .status(log.getStatus())
                .durationMs(log.getDurationMs())
                .occurredAt(log.getOccurredAt())
                .build())
            .collect(Collectors.toList());

        return PagedResponse.<AuditLogResponse>builder()
            .content(content).page(logs.getNumber()).size(logs.getSize())
            .totalElements(logs.getTotalElements()).totalPages(logs.getTotalPages())
            .first(logs.isFirst()).last(logs.isLast()).empty(logs.isEmpty()).build();
    }

    @Override
    @Async
    public void log(String action, String resource, Long resourceId, String details, String status) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth != null ? auth.getName() : "SYSTEM";

            Map<String, Object> detailsMap = new LinkedHashMap<>();
            detailsMap.put("message", details);
            detailsMap.put("timestamp", LocalDateTime.now().toString());

            AuditLog auditLog = AuditLog.builder()
                .action(action)
                .resource(resource)
                .resourceId(resourceId)
                .details(objectMapper.writeValueAsString(detailsMap))
                .ipAddress(null)
                .status(status)
                .occurredAt(LocalDateTime.now())
                .build();
            auditLogRepository.save(auditLog);
        } catch (Exception e) {
            // Silent fail for audit logging
        }
    }
}
