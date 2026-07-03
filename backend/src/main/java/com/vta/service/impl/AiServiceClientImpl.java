package com.vta.service.impl;

import com.vta.dto.response.AiDetectionResponse;
import com.vta.service.interfaces.AiServiceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;

@Service
@RequiredArgsConstructor
@Slf4j
public class AiServiceClientImpl implements AiServiceClient {

    private final RestTemplate restTemplate;

    @Value("${app.ai-service.url}")
    private String aiServiceUrl;

    @Value("${app.ai-service.timeout}")
    private int timeout;

    @Override
    public AiDetectionResponse detect(MultipartFile image) {
        return callAiService("/api/v1/detect", image);
    }

    @Override
    public AiDetectionResponse detectPlate(MultipartFile image) {
        return callAiService("/api/v1/detect/plate", image);
    }

    @Override
    public AiDetectionResponse detectBrand(MultipartFile image) {
        return callAiService("/api/v1/detect/brand", image);
    }

    @Override
    public AiDetectionResponse detectPassenger(MultipartFile image) {
        return callAiService("/api/v1/passenger", image);
    }

    @Override
    public AiDetectionResponse track(MultipartFile image, String trackingId) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            ByteArrayResource resource = new ByteArrayResource(image.getBytes()) {
                @Override
                public String getFilename() {
                    return image.getOriginalFilename();
                }
            };
            body.add("file", resource);
            body.add("tracking_id", trackingId);

            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            ResponseEntity<AiDetectionResponse> response = restTemplate.postForEntity(
                aiServiceUrl + "/api/v1/track", requestEntity, AiDetectionResponse.class);
            return response.getBody();
        } catch (IOException e) {
            log.error("Failed to call AI service", e);
            return AiDetectionResponse.builder().objects(Collections.emptyList()).build();
        }
    }

    @Override
    public boolean isHealthy() {
        try {
            ResponseEntity<String> response = restTemplate.getForEntity(
                aiServiceUrl + "/api/v1/health", String.class);
            return response.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            log.warn("AI service is not reachable: {}", e.getMessage());
            return false;
        }
    }

    private AiDetectionResponse callAiService(String endpoint, MultipartFile image) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            ByteArrayResource resource = new ByteArrayResource(image.getBytes()) {
                @Override
                public String getFilename() {
                    return image.getOriginalFilename();
                }
            };
            body.add("file", resource);

            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            ResponseEntity<AiDetectionResponse> response = restTemplate.postForEntity(
                aiServiceUrl + endpoint, requestEntity, AiDetectionResponse.class);
            return response.getBody();
        } catch (IOException e) {
            log.error("Failed to call AI service at {}", endpoint, e);
            return AiDetectionResponse.builder().objects(Collections.emptyList()).processingTimeMs(0).build();
        }
    }
}
