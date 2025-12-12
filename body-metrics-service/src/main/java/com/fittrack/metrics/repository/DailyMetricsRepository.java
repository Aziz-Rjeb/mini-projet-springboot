package com.fittrack.metrics.repository;

import com.fittrack.metrics.entity.DailyMetrics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository for DailyMetrics entity
 */
@Repository
public interface DailyMetricsRepository extends JpaRepository<DailyMetrics, Long> {

    List<DailyMetrics> findByUserIdOrderByDateDesc(String userId);

    Optional<DailyMetrics> findByUserIdAndDate(String userId, LocalDate date);
}

