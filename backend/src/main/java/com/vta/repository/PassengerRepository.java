package com.vta.repository;

import com.vta.entity.Passenger;
import com.vta.enums.PassengerType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Long> {

    List<Passenger> findByDetectionId(Long detectionId);

    List<Passenger> findByType(PassengerType type);

    long countByType(PassengerType type);
}
