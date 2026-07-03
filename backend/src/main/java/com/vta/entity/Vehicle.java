package com.vta.entity;

import com.vta.enums.VehicleType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle extends BaseEntity {

    @Column(name = "plate_number", length = 50)
    private String plateNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 30)
    private VehicleType type;

    @Column(name = "brand", length = 50)
    private String brand;

    @Column(name = "model", length = 50)
    private String model;

    @Column(name = "color", length = 30)
    private String color;

    @Column(name = "year")
    private Integer year;

    @Column(name = "country", length = 50)
    private String country;

    @Column(name = "state", length = 50)
    private String state;

    @Column(name = "confidence")
    private Double confidence;

    @Column(name = "first_seen_at")
    private LocalDateTime firstSeenAt;

    @Column(name = "last_seen_at")
    private LocalDateTime lastSeenAt;

    @Column(name = "total_detections")
    private Long totalDetections = 0L;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "is_blacklisted", nullable = false)
    private Boolean isBlacklisted = false;

    @Column(name = "is_unauthorized", nullable = false)
    private Boolean isUnauthorized = false;

    @OneToMany(mappedBy = "vehicle")
    @Builder.Default
    private Set<VehicleDetection> detections = new HashSet<>();

    @OneToMany(mappedBy = "vehicle")
    @Builder.Default
    private Set<VehicleTracking> trackings = new HashSet<>();

    @OneToMany(mappedBy = "vehicle")
    @Builder.Default
    private Set<VehicleImage> images = new HashSet<>();

    @OneToMany(mappedBy = "vehicle")
    @Builder.Default
    private Set<Trip> trips = new HashSet<>();

    @OneToMany(mappedBy = "vehicle")
    @Builder.Default
    private Set<Alert> alerts = new HashSet<>();

    @OneToMany(mappedBy = "vehicle")
    @Builder.Default
    private Set<SpeedRecord> speedRecords = new HashSet<>();
}
