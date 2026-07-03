package com.vta.repository;

import com.vta.entity.Alert;
import com.vta.enums.AlertSeverity;
import com.vta.enums.AlertType;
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
public interface AlertRepository extends JpaRepository<Alert, Long>, JpaSpecificationExecutor<Alert> {

    Page<Alert> findByType(AlertType type, Pageable pageable);

    Page<Alert> findBySeverity(AlertSeverity severity, Pageable pageable);

    Page<Alert> findByIsAcknowledgedFalse(Pageable pageable);

    long countByIsAcknowledgedFalse();

    long countBySeverityAndIsAcknowledgedFalse(AlertSeverity severity);

    long countByTypeAndOccurredAtAfter(AlertType type, LocalDateTime since);

    @Query("SELECT a.type, COUNT(a) FROM Alert a WHERE a.occurredAt >= :since GROUP BY a.type")
    List<Object[]> countByTypeSince(@Param("since") LocalDateTime since);

    @Query("SELECT a.severity, COUNT(a) FROM Alert a WHERE a.occurredAt >= :since AND a.isAcknowledged = false GROUP BY a.severity")
    List<Object[]> countUnacknowledgedBySeverity(@Param("since") LocalDateTime since);
}
