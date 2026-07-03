package com.vta.service.impl;

import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.VehicleResponse;
import com.vta.entity.Vehicle;
import com.vta.exception.ResourceNotFoundException;
import com.vta.mapper.VehicleMapper;
import com.vta.repository.VehicleRepository;
import com.vta.service.interfaces.VehicleService;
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
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;

    @Override
    public PagedResponse<VehicleResponse> getAllVehicles(int page, int size, String sortBy, String sortDir, String search) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Vehicle> vehicles = search != null && !search.isEmpty()
            ? vehicleRepository.search(search, pageable)
            : vehicleRepository.findAll(pageable);

        List<VehicleResponse> content = vehicles.getContent().stream()
            .map(vehicleMapper::toResponse)
            .collect(Collectors.toList());

        return PagedResponse.<VehicleResponse>builder()
            .content(content).page(vehicles.getNumber()).size(vehicles.getSize())
            .totalElements(vehicles.getTotalElements()).totalPages(vehicles.getTotalPages())
            .first(vehicles.isFirst()).last(vehicles.isLast()).empty(vehicles.isEmpty()).build();
    }

    @Override
    public VehicleResponse getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vehicle", "id", id));
        return vehicleMapper.toResponse(vehicle);
    }

    @Override
    public VehicleResponse getVehicleByPlateNumber(String plateNumber) {
        Vehicle vehicle = vehicleRepository.findByPlateNumber(plateNumber)
            .orElseThrow(() -> new ResourceNotFoundException("Vehicle", "plateNumber", plateNumber));
        return vehicleMapper.toResponse(vehicle);
    }

    @Override
    public PagedResponse<VehicleResponse> searchVehicles(String query, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("lastSeenAt").descending());
        Page<Vehicle> vehicles = vehicleRepository.search(query, pageable);
        List<VehicleResponse> content = vehicles.getContent().stream()
            .map(vehicleMapper::toResponse).collect(Collectors.toList());
        return PagedResponse.<VehicleResponse>builder()
            .content(content).page(vehicles.getNumber()).size(vehicles.getSize())
            .totalElements(vehicles.getTotalElements()).totalPages(vehicles.getTotalPages())
            .first(vehicles.isFirst()).last(vehicles.isLast()).empty(vehicles.isEmpty()).build();
    }

    @Override
    public List<String> getAllBrands() {
        return vehicleRepository.findAllBrands();
    }

    @Override
    public List<String> getModelsByBrand(String brand) {
        return vehicleRepository.findModelsByBrand(brand);
    }
}
