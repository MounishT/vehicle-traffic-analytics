package com.vta.dto.request;

import com.vta.enums.CameraType;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CameraRequest {
    @NotBlank(message = "Camera name is required")
    private String name;

    private String location;
    private Double latitude;
    private Double longitude;

    @NotBlank(message = "Camera type is required")
    private CameraType type;

    private String url;
    private String username;
    private String password;
    private Integer speedLimit;
    private String direction;
    private Integer laneCount;
    private Boolean isActive;
}
