package com.vta.repository;

import com.vta.entity.VehicleTracking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleTrackingRepository extends JpaRepository<VehicleTracking, Long> {

    Page<VehicleTracking> findByVehicleId(Long vehicleId, Pageable pageable);

    Optional<VehicleTracking> findByTrackingId(String trackingId);

    List<VehicleTracking> findByIsActiveTrue();

    @Query("SELECT t FROM VehicleTracking t WHERE t.isActive = true AND t.exitTime IS NULL")
    List<VehicleTracking> findActiveTrackings();

    @Query("SELECT AVG(t.averageSpeed) FROM VehicleTracking t WHERE t.averageSpeed IS NOT NULL")
    Double averageTrackingSpeed();

    @Query("SELECT MAX(t.maximumSpeed) FROM VehicleTracking t WHERE t.maximumSpeed IS NOT NULL")
    Double maxTrackingSpeed();
}
