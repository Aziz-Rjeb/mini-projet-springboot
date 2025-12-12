package com.fittrack.workout.repository;

import com.fittrack.workout.entity.PersonalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for PersonalRecord entity
 */
@Repository
public interface PersonalRecordRepository extends JpaRepository<PersonalRecord, Long> {

    List<PersonalRecord> findByUserId(String userId);

    Optional<PersonalRecord> findByUserIdAndExerciseId(String userId, Long exerciseId);
}

