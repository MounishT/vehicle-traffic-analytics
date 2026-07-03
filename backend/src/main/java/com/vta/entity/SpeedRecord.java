package com.vta.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "speed_records")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpeedRecord extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "detection_id")
    private VehicleDetection detection;

    @Column(name = "current_speed")
    private Double currentSpeed;

    @Column(name = "average_speed")
    private Double averageSpeed;

    @Column(name = "maximum_speed")
    private Double maximumSpeed;

    @Column(name = "speed_limit")
    private Integer speedLimit;

    @Column(name = "is_overspeed", nullable = false)
    private Boolean isOverspeed = false;

    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordedAt;
}
