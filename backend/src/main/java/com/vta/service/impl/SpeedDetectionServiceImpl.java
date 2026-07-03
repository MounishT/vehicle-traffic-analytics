package com.vta.service.impl;

import com.vta.dto.response.PagedResponse;
import com.vta.entity.SpeedRecord;
import com.vta.repository.SpeedRecordRepository;
import com.vta.service.interfaces.SpeedDetectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SpeedDetectionServiceImpl implements SpeedDetectionService {

    private final SpeedRecordRepository speedRecordRepository;

    @Override
    public PagedResponse<SpeedRecord> getSpeedRecords(Long vehicleId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("recordedAt").descending());
        Page<SpeedRecord> records = speedRecordRepository.findByVehicleId(vehicleId, pageable);
        return PagedResponse.<SpeedRecord>builder()
            .content(records.getContent()).page(records.getNumber()).size(records.getSize())
            .totalElements(records.getTotalElements()).totalPages(records.getTotalPages())
            .first(records.isFirst()).last(records.isLast()).empty(records.isEmpty()).build();
    }

    @Override
    public List<SpeedRecord> getOverspeedVehicles() {
        return speedRecordRepository.findByIsOverspeedTrueAndRecordedAtAfter(LocalDateTime.now().minusHours(24));
    }

    @Override
    public long getOverspeedCount() {
        return speedRecordRepository.countByIsOverspeedTrueAndRecordedAtAfter(LocalDateTime.now().minusHours(24));
    }
}
