package com.vta.repository;

import com.vta.entity.Trip;
import com.vta.enums.TripStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long>, JpaSpecificationExecutor<Trip> {

    Page<Trip> findByVehicleId(Long vehicleId, Pageable pageable);

    Page<Trip> findByStatus(TripStatus status, Pageable pageable);

    long countByStatus(TripStatus status);

    long countByStatusAndStartTimeBetween(TripStatus status, LocalDateTime start, LocalDateTime end);

    @Query("SELECT COUNT(t) FROM Trip t WHERE t.actualArrivalTime <= t.expectedArrivalTime " +
           "AND t.startTime >= :since")
    long countOnTimeTrips(@Param("since") LocalDateTime since);

    @Query("SELECT COUNT(t) FROM Trip t WHERE t.actualArrivalTime > t.expectedArrivalTime " +
           "AND t.startTime >= :since")
    long countLateTrips(@Param("since") LocalDateTime since);

    @Query("SELECT AVG(t.durationMinutes) FROM Trip t WHERE t.durationMinutes IS NOT NULL")
    Double averageTripDuration();
}
