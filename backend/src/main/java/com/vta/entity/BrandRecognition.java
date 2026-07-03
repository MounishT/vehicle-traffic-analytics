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
@Table(name = "brand_recognition")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BrandRecognition extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "detection_id", nullable = false)
    private VehicleDetection detection;

    @Column(name = "brand", nullable = false, length = 50)
    private String brand;

    @Column(name = "model", length = 50)
    private String model;

    @Column(name = "confidence", nullable = false)
    private Double confidence;

    @Column(name = "method", length = 50)
    private String method;
}
