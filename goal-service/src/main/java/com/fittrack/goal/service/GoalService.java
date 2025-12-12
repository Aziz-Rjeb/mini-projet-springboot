package com.fittrack.goal.service;

import com.fittrack.goal.dto.GoalRequestDTO;
import com.fittrack.goal.dto.GoalResponseDTO;
import com.fittrack.goal.entity.FitnessGoal;
import com.fittrack.goal.event.PersonalRecordAchievedEvent;
import com.fittrack.goal.event.WeightLoggedEvent;
import com.fittrack.goal.event.WorkoutCompletedEvent;
import com.fittrack.goal.repository.FitnessGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for fitness goal operations
 */
@Service
public class GoalService {

    @Autowired
    private FitnessGoalRepository fitnessGoalRepository;

    /**
     * Create a new fitness goal
     */
    public GoalResponseDTO createGoal(GoalRequestDTO request) {
        FitnessGoal goal = new FitnessGoal();
        goal.setUserId(request.getUserId());
        goal.setType(request.getType());
        goal.setTargetValue(request.getTargetValue());
        goal.setCurrentValue(request.getCurrentValue() != null ? request.getCurrentValue() : 0.0);
        goal.setDeadline(request.getDeadline());
        goal.setDescription(request.getDescription());
        goal.setStatus(FitnessGoal.GoalStatus.IN_PROGRESS);
        goal.setCreatedAt(LocalDateTime.now());
        goal.setUpdatedAt(LocalDateTime.now());

        goal = fitnessGoalRepository.save(goal);
        return convertToResponseDTO(goal);
    }

    /**
     * Get goals by user ID
     */
    public List<GoalResponseDTO> getGoalsByUserId(String userId) {
        List<FitnessGoal> goals = fitnessGoalRepository.findByUserId(userId);
        return goals.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get goal by ID
     */
    public GoalResponseDTO getGoalById(Long id) {
        FitnessGoal goal = fitnessGoalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goal not found"));
        return convertToResponseDTO(goal);
    }

    /**
     * Update goal progress
     */
    public GoalResponseDTO updateGoalProgress(Long id, Double currentValue) {
        FitnessGoal goal = fitnessGoalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goal not found"));

        goal.setCurrentValue(currentValue);
        goal.setUpdatedAt(LocalDateTime.now());

        // Check if goal is completed
        if (isGoalCompleted(goal)) {
            goal.setStatus(FitnessGoal.GoalStatus.COMPLETED);
        }

        goal = fitnessGoalRepository.save(goal);
        return convertToResponseDTO(goal);
    }

    /**
     * Update goals based on workout event
     */
    public void updateGoalsBasedOnWorkout(WorkoutCompletedEvent event) {
        List<FitnessGoal> strengthGoals = fitnessGoalRepository
                .findByUserIdAndStatus(event.getUserId(), FitnessGoal.GoalStatus.IN_PROGRESS)
                .stream()
                .filter(goal -> goal.getType().equals("STRENGTH") || goal.getType().equals("MUSCLE_GAIN"))
                .collect(Collectors.toList());

        for (FitnessGoal goal : strengthGoals) {
            goal.setCurrentValue(goal.getCurrentValue() + event.getTotalVolume());
            goal.setUpdatedAt(LocalDateTime.now());
            if (isGoalCompleted(goal)) {
                goal.setStatus(FitnessGoal.GoalStatus.COMPLETED);
            }
            fitnessGoalRepository.save(goal);
        }
    }

    /**
     * Update goals based on weight event
     */
    public void updateGoalsBasedOnWeight(WeightLoggedEvent event) {
        List<FitnessGoal> weightGoals = fitnessGoalRepository
                .findByUserIdAndStatus(event.getUserId(), FitnessGoal.GoalStatus.IN_PROGRESS)
                .stream()
                .filter(goal -> goal.getType().equals("WEIGHT_LOSS"))
                .collect(Collectors.toList());

        for (FitnessGoal goal : weightGoals) {
            goal.setCurrentValue(event.getWeight());
            goal.setUpdatedAt(LocalDateTime.now());
            if (isGoalCompleted(goal)) {
                goal.setStatus(FitnessGoal.GoalStatus.COMPLETED);
            }
            fitnessGoalRepository.save(goal);
        }
    }

    /**
     * Update goals based on personal record event
     */
    public void updateGoalsBasedOnPersonalRecord(PersonalRecordAchievedEvent event) {
        List<FitnessGoal> strengthGoals = fitnessGoalRepository
                .findByUserIdAndStatus(event.getUserId(), FitnessGoal.GoalStatus.IN_PROGRESS)
                .stream()
                .filter(goal -> goal.getType().equals("STRENGTH"))
                .collect(Collectors.toList());

        for (FitnessGoal goal : strengthGoals) {
            goal.setCurrentValue(event.getNewRecord());
            goal.setUpdatedAt(LocalDateTime.now());
            if (isGoalCompleted(goal)) {
                goal.setStatus(FitnessGoal.GoalStatus.COMPLETED);
            }
            fitnessGoalRepository.save(goal);
        }
    }

    /**
     * Check if goal is completed
     */
    private boolean isGoalCompleted(FitnessGoal goal) {
        if (goal.getType().equals("WEIGHT_LOSS")) {
            return goal.getCurrentValue() <= goal.getTargetValue();
        } else {
            return goal.getCurrentValue() >= goal.getTargetValue();
        }
    }

    /**
     * Convert entity to response DTO
     */
    private GoalResponseDTO convertToResponseDTO(FitnessGoal goal) {
        GoalResponseDTO dto = new GoalResponseDTO();
        dto.setId(goal.getId());
        dto.setUserId(goal.getUserId());
        dto.setType(goal.getType());
        dto.setTargetValue(goal.getTargetValue());
        dto.setCurrentValue(goal.getCurrentValue());
        dto.setDeadline(goal.getDeadline());
        dto.setStatus(goal.getStatus().name());
        dto.setDescription(goal.getDescription());

        // Calculate progress percentage
        double progress = 0.0;
        if (goal.getTargetValue() != 0) {
            if (goal.getType().equals("WEIGHT_LOSS")) {
                progress = ((goal.getCurrentValue() - goal.getTargetValue()) / 
                           (goal.getCurrentValue() > 0 ? goal.getCurrentValue() : 1)) * 100;
            } else {
                progress = (goal.getCurrentValue() / goal.getTargetValue()) * 100;
            }
        }
        dto.setProgressPercentage(Math.max(0, Math.min(100, progress)));

        return dto;
    }
}

