package com.vta.service.interfaces;

import com.vta.dto.response.BrandRecognitionResponse;

public interface BrandRecognitionService {
    BrandRecognitionResponse getBrandByDetectionId(Long detectionId);
}
