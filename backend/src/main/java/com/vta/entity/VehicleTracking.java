package com.vta.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "vehicle_tracking")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleTracking extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "detection_id", nullable = false)
    private VehicleDetection detection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(name = "tracking_id", nullable = false, length = 100)
    private String trackingId;

    @Column(name = "entry_time")
    private LocalDateTime entryTime;

    @Column(name = "exit_time")
    private LocalDateTime exitTime;

    @Column(name = "duration_seconds")
    private Long durationSeconds;

    @Column(name = "distance_meters")
    private Double distanceMeters;

    @Column(name = "average_speed")
    private Double averageSpeed;

    @Column(name = "maximum_speed")
    private Double maximumSpeed;

    @Column(name = "movement_history", columnDefinition = "jsonb")
    private String movementHistory;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}
