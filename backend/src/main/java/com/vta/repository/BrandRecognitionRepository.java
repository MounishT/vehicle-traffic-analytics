package com.vta.repository;

import com.vta.entity.BrandRecognition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandRecognitionRepository extends JpaRepository<BrandRecognition, Long> {

    Optional<BrandRecognition> findByDetectionId(Long detectionId);
}
