package com.fittrack.goal.repository;

import com.fittrack.goal.entity.FitnessGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for FitnessGoal entity
 */
@Repository
public interface FitnessGoalRepository extends JpaRepository<FitnessGoal, Long> {

    List<FitnessGoal> findByUserId(String userId);

    List<FitnessGoal> findByUserIdAndStatus(String userId, FitnessGoal.GoalStatus status);
}

