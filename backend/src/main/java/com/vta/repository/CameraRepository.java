package com.vta.repository;

import com.vta.entity.Camera;
import com.vta.enums.CameraStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CameraRepository extends JpaRepository<Camera, Long> {

    List<Camera> findByStatus(CameraStatus status);

    List<Camera> findByIsActiveTrue();

    long countByStatus(CameraStatus status);

    long countByIsActiveTrue();

    @Query("SELECT c.location, COUNT(c) FROM Camera c GROUP BY c.location")
    List<Object[]> countByLocation();

    @Query("SELECT c FROM Camera c WHERE c.lastHeartbeatAt < :timeout OR c.lastHeartbeatAt IS NULL")
    List<Camera> findCamerasNeedingHealthCheck(@org.springframework.data.repository.query.Param("timeout") LocalDateTime timeout);
}
