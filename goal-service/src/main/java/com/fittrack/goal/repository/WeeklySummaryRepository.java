package com.fittrack.goal.repository;

import com.fittrack.goal.entity.WeeklySummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository for WeeklySummary entity
 */
@Repository
public interface WeeklySummaryRepository extends JpaRepository<WeeklySummary, Long> {

    List<WeeklySummary> findByUserId(String userId);

    Optional<WeeklySummary> findByUserIdAndWeekStart(String userId, LocalDate weekStart);
}

