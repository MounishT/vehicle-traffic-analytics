package com.vta.repository;

import com.vta.entity.AiDetectionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiDetectionHistoryRepository extends JpaRepository<AiDetectionHistory, Long> {
}
