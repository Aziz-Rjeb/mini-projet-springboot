package com.fittrack.workout.repository;

import com.fittrack.workout.entity.ExerciseSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for ExerciseSet entity
 */
@Repository
public interface ExerciseSetRepository extends JpaRepository<ExerciseSet, Long> {

}

