package com.vta.repository;

import com.vta.entity.VehicleDetection;
import com.vta.enums.VehicleType;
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
public interface VehicleDetectionRepository extends JpaRepository<VehicleDetection, Long>, JpaSpecificationExecutor<VehicleDetection> {

    Page<VehicleDetection> findByVehicleId(Long vehicleId, Pageable pageable);

    Page<VehicleDetection> findByCameraId(Long cameraId, Pageable pageable);

    @Query("SELECT d FROM VehicleDetection d WHERE d.detectedAt BETWEEN :start AND :end")
    List<VehicleDetection> findByDateRange(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("SELECT COUNT(d) FROM VehicleDetection d WHERE d.detectedAt >= :since")
    long countDetectionsSince(@Param("since") LocalDateTime since);

    @Query("SELECT COUNT(DISTINCT d.vehicle.id) FROM VehicleDetection d WHERE d.detectedAt >= :since")
    long countDistinctVehiclesSince(@Param("since") LocalDateTime since);

    @Query("SELECT d.vehicle.type, COUNT(d) FROM VehicleDetection d WHERE d.detectedAt >= :since GROUP BY d.vehicle.type")
    List<Object[]> countByVehicleTypeSince(@Param("since") LocalDateTime since);

    @Query("SELECT FUNCTION('DATE', d.detectedAt), COUNT(d) FROM VehicleDetection d " +
           "WHERE d.detectedAt >= :since GROUP BY FUNCTION('DATE', d.detectedAt) ORDER BY FUNCTION('DATE', d.detectedAt)")
    List<Object[]> dailyDetectionCount(@Param("since") LocalDateTime since);

    @Query("SELECT AVG(d.speed) FROM VehicleDetection d WHERE d.speed IS NOT NULL AND d.detectedAt >= :since")
    Double averageSpeedSince(@Param("since") LocalDateTime since);

    @Query("SELECT MAX(d.speed) FROM VehicleDetection d WHERE d.speed IS NOT NULL AND d.detectedAt >= :since")
    Double maxSpeedSince(@Param("since") LocalDateTime since);

    @Query("SELECT d FROM VehicleDetection d WHERE d.speed IS NOT NULL AND d.speed > :speedThreshold AND d.detectedAt >= :since")
    List<VehicleDetection> findOverspeedVehicles(@Param("speedThreshold") double speedThreshold, @Param("since") LocalDateTime since);
}
