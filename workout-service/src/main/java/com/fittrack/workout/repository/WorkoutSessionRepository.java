package com.fittrack.workout.repository;

import com.fittrack.workout.entity.WorkoutSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for WorkoutSession entity
 */
@Repository
public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {

    List<WorkoutSession> findByUserId(String userId);

    List<WorkoutSession> findByUserIdAndDateBetween(String userId, LocalDateTime startDate, LocalDateTime endDate);

    List<WorkoutSession> findByUserIdOrderByDateDesc(String userId);
}

