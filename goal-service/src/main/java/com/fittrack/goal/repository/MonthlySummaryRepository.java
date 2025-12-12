package com.fittrack.goal.repository;

import com.fittrack.goal.entity.MonthlySummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for MonthlySummary entity
 */
@Repository
public interface MonthlySummaryRepository extends JpaRepository<MonthlySummary, Long> {

    List<MonthlySummary> findByUserId(String userId);

    Optional<MonthlySummary> findByUserIdAndMonth(String userId, String month);
}

