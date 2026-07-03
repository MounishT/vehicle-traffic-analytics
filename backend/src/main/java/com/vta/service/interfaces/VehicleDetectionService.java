package com.vta.service.interfaces;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleDetectionResponse;

import java.time.LocalDateTime;

public interface VehicleDetectionService {
    PagedResponse<VehicleDetectionResponse> getAllDetections(int page, int size, String sortBy, String sortDir);
    VehicleDetectionResponse getDetectionById(Long id);
    PagedResponse<VehicleDetectionResponse> getDetectionsByVehicleId(Long vehicleId, int page, int size);
    PagedResponse<VehicleDetectionResponse> getDetectionsByCameraId(Long cameraId, int page, int size);
}
