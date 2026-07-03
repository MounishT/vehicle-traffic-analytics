package com.vta.service.impl;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleTrackingResponse;
import com.vta.entity.VehicleTracking;
import com.vta.exception.ResourceNotFoundException;
import com.vta.repository.VehicleTrackingRepository;
import com.vta.service.interfaces.VehicleTrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehicleTrackingServiceImpl implements VehicleTrackingService {

    private final VehicleTrackingRepository trackingRepository;

    @Override
    public PagedResponse<VehicleTrackingResponse> getAllTrackings(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<VehicleTracking> trackings = trackingRepository.findAll(pageable);
        List<VehicleTrackingResponse> content = trackings.getContent().stream().map(this::toResponse).collect(Collectors.toList());
        return PagedResponse.<VehicleTrackingResponse>builder()
            .content(content).page(trackings.getNumber()).size(trackings.getSize())
            .totalElements(trackings.getTotalElements()).totalPages(trackings.getTotalPages())
            .first(trackings.isFirst()).last(trackings.isLast()).empty(trackings.isEmpty()).build();
    }

    @Override
    public VehicleTrackingResponse getTrackingById(Long id) {
        VehicleTracking tracking = trackingRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Tracking", "id", id));
        return toResponse(tracking);
    }

    @Override
    public VehicleTrackingResponse getTrackingByTrackingId(String trackingId) {
        VehicleTracking tracking = trackingRepository.findByTrackingId(trackingId)
            .orElseThrow(() -> new ResourceNotFoundException("Tracking", "trackingId", trackingId));
        return toResponse(tracking);
    }

    @Override
    public List<VehicleTrackingResponse> getActiveTrackings() {
        return trackingRepository.findActiveTrackings().stream()
            .map(this::toResponse).collect(Collectors.toList());
    }

    private VehicleTrackingResponse toResponse(VehicleTracking t) {
        return VehicleTrackingResponse.builder()
            .id(t.getId()).vehicleId(t.getVehicle().getId()).detectionId(t.getDetection().getId())
            .trackingId(t.getTrackingId()).entryTime(t.getEntryTime()).exitTime(t.getExitTime())
            .durationSeconds(t.getDurationSeconds()).distanceMeters(t.getDistanceMeters())
            .averageSpeed(t.getAverageSpeed()).maximumSpeed(t.getMaximumSpeed())
            .movementHistory(t.getMovementHistory()).isActive(t.getIsActive()).build();
    }
}
