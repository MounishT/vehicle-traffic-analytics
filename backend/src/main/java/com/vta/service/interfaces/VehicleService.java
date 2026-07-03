package com.vta.service.interfaces;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleResponse;

import java.util.List;

public interface VehicleService {
    PagedResponse<VehicleResponse> getAllVehicles(int page, int size, String sortBy, String sortDir, String search);
    VehicleResponse getVehicleById(Long id);
    VehicleResponse getVehicleByPlateNumber(String plateNumber);
    PagedResponse<VehicleResponse> searchVehicles(String query, int page, int size);
    List<String> getAllBrands();
    List<String> getModelsByBrand(String brand);
}
