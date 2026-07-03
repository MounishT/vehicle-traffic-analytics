package com.vta.service.interfaces;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleTrackingResponse;

import java.util.List;

public interface VehicleTrackingService {
    PagedResponse<VehicleTrackingResponse> getAllTrackings(int page, int size, String sortBy, String sortDir);
    VehicleTrackingResponse getTrackingById(Long id);
    VehicleTrackingResponse getTrackingByTrackingId(String trackingId);
    List<VehicleTrackingResponse> getActiveTrackings();
}
