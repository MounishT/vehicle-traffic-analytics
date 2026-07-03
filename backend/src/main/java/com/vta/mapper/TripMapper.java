package com.vta.mapper;

import com.vta.dto.response.TripResponse;
import com.vta.entity.Trip;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TripMapper {

    @Mapping(target = "vehicleId", source = "vehicle.id")
    @Mapping(target = "plateNumber", source = "vehicle.plateNumber")
    @Mapping(target = "cameraId", source = "camera.id")
    @Mapping(target = "cameraName", source = "camera.name")
    @Mapping(target = "isOnTime", expression = "java(trip.isOnTime())")
    @Mapping(target = "isLate", expression = "java(trip.isLate())")
    @Mapping(target = "isEarly", expression = "java(trip.isEarly())")
    TripResponse toResponse(Trip trip);
}
