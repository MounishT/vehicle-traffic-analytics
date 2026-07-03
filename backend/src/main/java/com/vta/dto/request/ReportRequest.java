package com.vta.dto.request;

import com.vta.enums.ReportFormat;
import com.vta.enums.ReportType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportRequest {
    @NotNull(message = "Report type is required")
    private ReportType type;

    @NotBlank(message = "Report name is required")
    private String name;

    @NotNull(message = "Report format is required")
    private ReportFormat format;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Long vehicleId;
    private Long cameraId;
}
