package com.vta.repository;

import com.vta.entity.Report;
import com.vta.enums.ReportType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    Page<Report> findByGeneratedById(Long userId, Pageable pageable);

    List<Report> findByType(ReportType type);

    Page<Report> findByType(ReportType type, Pageable pageable);
}
