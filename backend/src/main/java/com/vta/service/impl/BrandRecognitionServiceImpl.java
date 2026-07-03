package com.vta.service.impl;

import com.vta.dto.response.BrandRecognitionResponse;
import com.vta.repository.BrandRecognitionRepository;
import com.vta.service.interfaces.BrandRecognitionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BrandRecognitionServiceImpl implements BrandRecognitionService {

    private final BrandRecognitionRepository brandRecognitionRepository;

    @Override
    public BrandRecognitionResponse getBrandByDetectionId(Long detectionId) {
        return brandRecognitionRepository.findByDetectionId(detectionId)
            .map(b -> BrandRecognitionResponse.builder()
                .brand(b.getBrand()).model(b.getModel())
                .confidence(b.getConfidence()).method(b.getMethod())
                .build())
            .orElse(null);
    }
}
