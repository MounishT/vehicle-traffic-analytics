package com.vta.entity;

import com.vta.enums.DetectionStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "vehicle_detections")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDetection extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "camera_id", nullable = false)
    private Camera camera;

    @Column(name = "tracking_id", length = 100)
    private String trackingId;

    @Column(name = "confidence", nullable = false)
    private Double confidence;

    @Column(name = "speed")
    private Double speed;

    @Column(name = "lane", length = 20)
    private String lane;

    @Column(name = "direction", length = 20)
    private String direction;

    @Column(name = "gps_latitude")
    private Double gpsLatitude;

    @Column(name = "gps_longitude")
    private Double gpsLongitude;

    @Column(name = "detected_at", nullable = false)
    private LocalDateTime detectedAt;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "plate_image_url", length = 500)
    private String plateImageUrl;

    @Column(name = "plate_number", length = 50)
    private String plateNumber;

    @Column(name = "plate_confidence")
    private Double plateConfidence;

    @Column(name = "bounding_box", length = 255)
    private String boundingBox;

    @Column(name = "is_processed", nullable = false)
    private Boolean isProcessed = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private DetectionStatus status = DetectionStatus.DETECTED;

    @OneToOne(mappedBy = "detection")
    private VehicleTracking tracking;

    @OneToOne(mappedBy = "detection")
    private BrandRecognition brandRecognition;

    @OneToOne(mappedBy = "detection")
    private AiDetectionHistory aiDetectionHistory;
}
