package com.vta.mapper;

import com.vta.dto.response.VehicleDetectionResponse;
import com.vta.entity.VehicleDetection;
import com.vta.entity.BrandRecognition;
import com.vta.entity.Passenger;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VehicleDetectionMapper {

    @Mapping(target = "vehicleId", source = "vehicle.id")
    @Mapping(target = "plateNumber", source = "vehicle.plateNumber")
    @Mapping(target = "vehicleType", source = "vehicle.type")
    @Mapping(target = "vehicleBrand", source = "vehicle.brand")
    @Mapping(target = "vehicleColor", source = "vehicle.color")
    @Mapping(target = "cameraId", source = "camera.id")
    @Mapping(target = "cameraName", source = "camera.name")
    @Mapping(target = "cameraLocation", source = "camera.location")
    @Mapping(target = "brandInfo", ignore = true)
    @Mapping(target = "passengerInfo", ignore = true)
    VehicleDetectionResponse toResponse(VehicleDetection detection);

    default VehicleDetectionResponse.BrandInfo mapBrandInfo(BrandRecognition brandRecognition) {
        if (brandRecognition == null) return null;
        return VehicleDetectionResponse.BrandInfo.builder()
            .brand(brandRecognition.getBrand())
            .model(brandRecognition.getModel())
            .confidence(brandRecognition.getConfidence())
            .build();
    }

    default VehicleDetectionResponse.PassengerInfo mapPassengerInfo(Set<Passenger> passengers) {
        if (passengers == null || passengers.isEmpty()) return null;
        int total = passengers.stream().mapToInt(Passenger::getCount).sum();
        double occupancy = passengers.stream()
            .mapToDouble(Passenger::getSeatOccupancyPercentage)
            .average().orElse(0);
        return VehicleDetectionResponse.PassengerInfo.builder()
            .count(total)
            .seatOccupancy(occupancy)
            .build();
    }
}
