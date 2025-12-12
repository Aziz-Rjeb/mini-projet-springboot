package com.fittrack.workout.service;

import com.fittrack.workout.dto.ExerciseSetDTO;
import com.fittrack.workout.dto.WorkoutSessionRequestDTO;
import com.fittrack.workout.dto.WorkoutSessionResponseDTO;
import com.fittrack.workout.entity.Exercise;
import com.fittrack.workout.entity.ExerciseSet;
import com.fittrack.workout.entity.PersonalRecord;
import com.fittrack.workout.entity.WorkoutSession;
import com.fittrack.workout.event.PersonalRecordAchievedEvent;
import com.fittrack.workout.event.WorkoutCompletedEvent;
import com.fittrack.workout.repository.ExerciseRepository;
import com.fittrack.workout.repository.ExerciseSetRepository;
import com.fittrack.workout.repository.PersonalRecordRepository;
import com.fittrack.workout.repository.WorkoutSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service for workout session operations
 */
@Service
public class WorkoutService {

    @Autowired
    private WorkoutSessionRepository workoutSessionRepository;

    @Autowired
    private ExerciseRepository exerciseRepository;

    @Autowired
    private ExerciseSetRepository exerciseSetRepository;

    @Autowired
    private PersonalRecordRepository personalRecordRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    /**
     * Create a new workout session
     */
    @Transactional
    public WorkoutSessionResponseDTO createWorkoutSession(WorkoutSessionRequestDTO request) {
        WorkoutSession session = new WorkoutSession();
        session.setUserId(request.getUserId());
        session.setDate(request.getDate());
        session.setDuration(request.getDuration());
        session.setNotes(request.getNotes());
        session.setTotalVolume(0.0);
        session.setCreatedAt(LocalDateTime.now());

        session = workoutSessionRepository.save(session);

        return convertToResponseDTO(session);
    }

    /**
     * Add exercise set to workout session
     */
    @Transactional
    public WorkoutSessionResponseDTO addExerciseSet(Long workoutId, ExerciseSetDTO setDTO) {
        WorkoutSession session = workoutSessionRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout session not found"));

        Exercise exercise = exerciseRepository.findById(setDTO.getExerciseId())
                .orElseThrow(() -> new RuntimeException("Exercise not found"));

        ExerciseSet exerciseSet = new ExerciseSet();
        exerciseSet.setWorkoutSession(session);
        exerciseSet.setExercise(exercise);
        exerciseSet.setSetNumber(setDTO.getSetNumber());
        exerciseSet.setReps(setDTO.getReps());
        exerciseSet.setWeight(setDTO.getWeight());
        exerciseSet.setNotes(setDTO.getNotes());

        exerciseSetRepository.save(exerciseSet);

        // Update total volume
        double volume = setDTO.getWeight() * setDTO.getReps();
        session.setTotalVolume(session.getTotalVolume() + volume);
        session = workoutSessionRepository.save(session);

        // Check for personal record
        checkAndUpdatePersonalRecord(session.getUserId(), exercise, setDTO.getWeight(), setDTO.getReps());

        // Publish workout completed event
        publishWorkoutCompletedEvent(session);

        return convertToResponseDTO(session);
    }

    /**
     * Get workout sessions by user ID
     */
    public List<WorkoutSessionResponseDTO> getWorkoutsByUserId(String userId) {
        List<WorkoutSession> sessions = workoutSessionRepository.findByUserIdOrderByDateDesc(userId);
        return sessions.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get workout session by ID
     */
    public WorkoutSessionResponseDTO getWorkoutById(Long id) {
        WorkoutSession session = workoutSessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout session not found"));
        return convertToResponseDTO(session);
    }

    /**
     * Check and update personal record
     */
    private void checkAndUpdatePersonalRecord(String userId, Exercise exercise, Double weight, Integer reps) {
        Optional<PersonalRecord> existingRecord = personalRecordRepository
                .findByUserIdAndExerciseId(userId, exercise.getId());

        if (existingRecord.isPresent()) {
            PersonalRecord record = existingRecord.get();
            if (weight > record.getMaxWeight()) {
                Double previousRecord = record.getMaxWeight();
                record.setPreviousRecord(previousRecord);
                record.setMaxWeight(weight);
                record.setMaxReps(reps);
                record.setDate(LocalDateTime.now());
                personalRecordRepository.save(record);

                // Publish personal record event
                publishPersonalRecordEvent(userId, exercise, weight, previousRecord);
            }
        } else {
            PersonalRecord newRecord = new PersonalRecord();
            newRecord.setUserId(userId);
            newRecord.setExercise(exercise);
            newRecord.setMaxWeight(weight);
            newRecord.setMaxReps(reps);
            newRecord.setDate(LocalDateTime.now());
            newRecord.setPreviousRecord(0.0);
            personalRecordRepository.save(newRecord);

            // Publish personal record event
            publishPersonalRecordEvent(userId, exercise, weight, 0.0);
        }
    }

    /**
     * Publish workout completed event to Kafka
     */
    private void publishWorkoutCompletedEvent(WorkoutSession session) {
        WorkoutCompletedEvent event = new WorkoutCompletedEvent();
        event.setWorkoutId(session.getId());
        event.setUserId(session.getUserId());
        event.setTotalVolume(session.getTotalVolume());
        event.setDuration(session.getDuration());
        event.setDate(session.getDate());
        kafkaProducerService.publishWorkoutCompleted(event);
    }

    /**
     * Publish personal record event to Kafka
     */
    private void publishPersonalRecordEvent(String userId, Exercise exercise, Double newRecord, Double previousRecord) {
        PersonalRecordAchievedEvent event = new PersonalRecordAchievedEvent();
        event.setUserId(userId);
        event.setExerciseId(exercise.getId());
        event.setExerciseName(exercise.getName());
        event.setNewRecord(newRecord);
        event.setPreviousRecord(previousRecord);
        event.setDate(LocalDateTime.now());
        kafkaProducerService.publishPersonalRecordAchieved(event);
    }

    /**
     * Convert entity to response DTO
     */
    private WorkoutSessionResponseDTO convertToResponseDTO(WorkoutSession session) {
        WorkoutSessionResponseDTO dto = new WorkoutSessionResponseDTO();
        dto.setId(session.getId());
        dto.setUserId(session.getUserId());
        dto.setDate(session.getDate());
        dto.setDuration(session.getDuration());
        dto.setNotes(session.getNotes());
        dto.setTotalVolume(session.getTotalVolume());
        dto.setCreatedAt(session.getCreatedAt());

        List<ExerciseSetDTO> sets = session.getExerciseSets().stream()
                .map(this::convertSetToDTO)
                .collect(Collectors.toList());
        dto.setExerciseSets(sets);

        return dto;
    }

    /**
     * Convert exercise set to DTO
     */
    private ExerciseSetDTO convertSetToDTO(ExerciseSet set) {
        ExerciseSetDTO dto = new ExerciseSetDTO();
        dto.setId(set.getId());
        dto.setExerciseId(set.getExercise().getId());
        dto.setExerciseName(set.getExercise().getName());
        dto.setSetNumber(set.getSetNumber());
        dto.setReps(set.getReps());
        dto.setWeight(set.getWeight());
        dto.setNotes(set.getNotes());
        return dto;
    }
}

