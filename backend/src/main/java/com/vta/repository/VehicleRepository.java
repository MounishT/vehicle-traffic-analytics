package com.vta.repository;

import com.vta.entity.Vehicle;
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
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long>, JpaSpecificationExecutor<Vehicle> {

    Optional<Vehicle> findByPlateNumber(String plateNumber);

    Page<Vehicle> findByType(VehicleType type, Pageable pageable);

    Page<Vehicle> findByBrand(String brand, Pageable pageable);

    Page<Vehicle> findByColor(String color, Pageable pageable);

    @Query("SELECT v FROM Vehicle v WHERE LOWER(v.plateNumber) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(v.brand) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(v.model) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(v.color) LIKE LOWER(CONCAT('%', :query, '%'))")
    Page<Vehicle> search(@Param("query") String query, Pageable pageable);

    @Query("SELECT v.brand, COUNT(v) FROM Vehicle v GROUP BY v.brand ORDER BY COUNT(v) DESC")
    List<Object[]> countByBrand();

    @Query("SELECT v.type, COUNT(v) FROM Vehicle v GROUP BY v.type")
    List<Object[]> countByType();

    long countByLastSeenAtAfter(LocalDateTime since);

    @Query("SELECT COUNT(v) FROM Vehicle v WHERE v.lastSeenAt >= :since")
    long countVehiclesSince(@Param("since") LocalDateTime since);

    @Query("SELECT DISTINCT v.brand FROM Vehicle v WHERE v.brand IS NOT NULL ORDER BY v.brand")
    List<String> findAllBrands();

    @Query("SELECT DISTINCT v.model FROM Vehicle v WHERE v.brand = :brand AND v.model IS NOT NULL")
    List<String> findModelsByBrand(@Param("brand") String brand);
}
