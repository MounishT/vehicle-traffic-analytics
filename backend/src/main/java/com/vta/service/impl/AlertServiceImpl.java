package com.vta.service.impl;

import com.vta.dto.response.AlertResponse;
import com.vta.dto.response.PagedResponse;
import com.vta.entity.Alert;
import com.vta.exception.ResourceNotFoundException;
import com.vta.mapper.AlertMapper;
import com.vta.repository.AlertRepository;
import com.vta.repository.UserRepository;
import com.vta.service.interfaces.AlertService;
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
public class AlertServiceImpl implements AlertService {

    private final AlertRepository alertRepository;
    private final AlertMapper alertMapper;
    private final UserRepository userRepository;

    @Override
    public PagedResponse<AlertResponse> getAllAlerts(int page, int size, String sortBy, String sortDir, String search) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Alert> alerts = alertRepository.findAll(pageable);

        List<AlertResponse> content = alerts.getContent().stream()
            .map(alertMapper::toResponse)
            .collect(Collectors.toList());

        return PagedResponse.<AlertResponse>builder()
            .content(content).page(alerts.getNumber()).size(alerts.getSize())
            .totalElements(alerts.getTotalElements()).totalPages(alerts.getTotalPages())
            .first(alerts.isFirst()).last(alerts.isLast()).empty(alerts.isEmpty()).build();
    }

    @Override
    public AlertResponse getAlertById(Long id) {
        Alert alert = alertRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Alert", "id", id));
        return alertMapper.toResponse(alert);
    }

    @Override
    @Transactional
    public AlertResponse acknowledgeAlert(Long id, Long userId) {
        Alert alert = alertRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Alert", "id", id));
        alert.setIsAcknowledged(true);
        alert.setAcknowledgedBy(userRepository.findById(userId).orElse(null));
        alert.setAcknowledgedAt(LocalDateTime.now());
        alert = alertRepository.save(alert);
        return alertMapper.toResponse(alert);
    }

    @Override
    public long getUnacknowledgedCount() {
        return alertRepository.countByIsAcknowledgedFalse();
    }
}
