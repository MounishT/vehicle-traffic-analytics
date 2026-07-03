package com.vta.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ai_detection_history")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiDetectionHistory extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "detection_id", nullable = false)
    private VehicleDetection detection;

    @Column(name = "raw_response", columnDefinition = "jsonb")
    private String rawResponse;

    @Column(name = "processing_time_ms")
    private Long processingTimeMs;

    @Column(name = "model_version", length = 50)
    private String modelVersion;

    @Column(name = "confidence")
    private Double confidence;

    @Column(name = "detected_objects", columnDefinition = "jsonb")
    private String detectedObjects;
}
