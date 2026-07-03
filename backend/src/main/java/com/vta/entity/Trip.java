package com.vta.entity;

import com.vta.enums.TripStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "trips")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Trip extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "camera_id", nullable = false)
    private Camera camera;

    @Column(name = "driver_name", length = 100)
    private String driverName;

    @Column(name = "source", length = 255)
    private String source;

    @Column(name = "destination", length = 255)
    private String destination;

    @Column(name = "distance_km")
    private Double distanceKm;

    @Column(name = "start_time")
    private LocalDateTime startTime;

    @Column(name = "expected_arrival_time")
    private LocalDateTime expectedArrivalTime;

    @Column(name = "actual_arrival_time")
    private LocalDateTime actualArrivalTime;

    @Column(name = "duration_minutes")
    private Long durationMinutes;

    @Column(name = "passenger_count")
    private Integer passengerCount;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TripStatus status = TripStatus.SCHEDULED;

    public boolean isOnTime() {
        if (actualArrivalTime == null || expectedArrivalTime == null) return false;
        return !actualArrivalTime.isAfter(expectedArrivalTime);
    }

    public boolean isLate() {
        if (actualArrivalTime == null || expectedArrivalTime == null) return false;
        return actualArrivalTime.isAfter(expectedArrivalTime);
    }

    public boolean isEarly() {
        if (actualArrivalTime == null || expectedArrivalTime == null) return false;
        return actualArrivalTime.isBefore(expectedArrivalTime);
    }
}
