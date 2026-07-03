package com.vta.mapper;

import com.vta.dto.response.AlertResponse;
import com.vta.entity.Alert;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AlertMapper {

    @Mapping(target = "vehicleId", source = "vehicle.id")
    @Mapping(target = "plateNumber", source = "vehicle.plateNumber")
    @Mapping(target = "cameraId", source = "camera.id")
    @Mapping(target = "cameraName", source = "camera.name")
    @Mapping(target = "acknowledgedBy", source = "acknowledgedBy.username")
    AlertResponse toResponse(Alert alert);
}
