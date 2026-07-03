package com.vta.service.interfaces;

import com.vta.dto.response.AiDetectionResponse;
import org.springframework.web.multipart.MultipartFile;

public interface AiServiceClient {
    AiDetectionResponse detect(MultipartFile image);
    AiDetectionResponse detectPlate(MultipartFile image);
    AiDetectionResponse detectBrand(MultipartFile image);
    AiDetectionResponse detectPassenger(MultipartFile image);
    AiDetectionResponse track(MultipartFile image, String trackingId);
    boolean isHealthy();
}
