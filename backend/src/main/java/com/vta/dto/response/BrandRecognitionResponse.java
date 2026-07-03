package com.vta.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BrandRecognitionResponse {
    private String brand;
    private String model;
    private Double confidence;
    private String method;
}
