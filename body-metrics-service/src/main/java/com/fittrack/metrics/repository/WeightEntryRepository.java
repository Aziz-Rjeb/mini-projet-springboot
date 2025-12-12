package com.fittrack.metrics.repository;

import com.fittrack.metrics.entity.WeightEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository for WeightEntry entity
 */
@Repository
public interface WeightEntryRepository extends JpaRepository<WeightEntry, Long> {

    List<WeightEntry> findByUserIdOrderByDateDesc(String userId);

    List<WeightEntry> findByUserIdAndDateBetween(String userId, LocalDateTime startDate, LocalDateTime endDate);

    Optional<WeightEntry> findFirstByUserIdOrderByDateDesc(String userId);
}

