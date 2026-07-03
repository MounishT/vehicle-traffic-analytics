package com.vta.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {
    private Long id;
    private String type;
    private String name;
    private String format;
    private String generatedBy;
    private LocalDateTime generatedAt;
    private String fileUrl;
    private Long fileSize;
    private String status;
}
