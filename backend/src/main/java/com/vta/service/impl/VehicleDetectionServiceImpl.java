package com.vta.service.impl;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleDetectionResponse;
import com.vta.entity.VehicleDetection;
import com.vta.exception.ResourceNotFoundException;
import com.vta.mapper.VehicleDetectionMapper;
import com.vta.repository.VehicleDetectionRepository;
import com.vta.service.interfaces.VehicleDetectionService;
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
public class VehicleDetectionServiceImpl implements VehicleDetectionService {

    private final VehicleDetectionRepository detectionRepository;
    private final VehicleDetectionMapper detectionMapper;

    @Override
    public PagedResponse<VehicleDetectionResponse> getAllDetections(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<VehicleDetection> detections = detectionRepository.findAll(pageable);

        List<VehicleDetectionResponse> content = detections.getContent().stream()
            .map(detectionMapper::toResponse)
            .collect(Collectors.toList());

        return PagedResponse.<VehicleDetectionResponse>builder()
            .content(content).page(detections.getNumber()).size(detections.getSize())
            .totalElements(detections.getTotalElements()).totalPages(detections.getTotalPages())
            .first(detections.isFirst()).last(detections.isLast()).empty(detections.isEmpty()).build();
    }

    @Override
    public VehicleDetectionResponse getDetectionById(Long id) {
        VehicleDetection detection = detectionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Detection", "id", id));
        return detectionMapper.toResponse(detection);
    }

    @Override
    public PagedResponse<VehicleDetectionResponse> getDetectionsByVehicleId(Long vehicleId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("detectedAt").descending());
        Page<VehicleDetection> detections = detectionRepository.findByVehicleId(vehicleId, pageable);
        List<VehicleDetectionResponse> content = detections.getContent().stream()
            .map(detectionMapper::toResponse).collect(Collectors.toList());
        return PagedResponse.<VehicleDetectionResponse>builder()
            .content(content).page(detections.getNumber()).size(detections.getSize())
            .totalElements(detections.getTotalElements()).totalPages(detections.getTotalPages())
            .first(detections.isFirst()).last(detections.isLast()).empty(detections.isEmpty()).build();
    }

    @Override
    public PagedResponse<VehicleDetectionResponse> getDetectionsByCameraId(Long cameraId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("detectedAt").descending());
        Page<VehicleDetection> detections = detectionRepository.findByCameraId(cameraId, pageable);
        List<VehicleDetectionResponse> content = detections.getContent().stream()
            .map(detectionMapper::toResponse).collect(Collectors.toList());
        return PagedResponse.<VehicleDetectionResponse>builder()
            .content(content).page(detections.getNumber()).size(detections.getSize())
            .totalElements(detections.getTotalElements()).totalPages(detections.getTotalPages())
            .first(detections.isFirst()).last(detections.isLast()).empty(detections.isEmpty()).build();
    }
}
