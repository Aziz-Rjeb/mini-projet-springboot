package com.fittrack.goal.service;

import com.fittrack.goal.client.BodyMetricsServiceClient;
import com.fittrack.goal.client.WorkoutServiceClient;
import com.fittrack.goal.dto.*;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for generating combined progress reports using Feign Clients
 */
@Service
public class ProgressReportService {

    private static final Logger logger = LoggerFactory.getLogger(ProgressReportService.class);

    @Autowired
    private GoalService goalService;

    @Autowired
    private WorkoutServiceClient workoutServiceClient;

    @Autowired
    private BodyMetricsServiceClient bodyMetricsServiceClient;

    /**
     * Generate comprehensive progress report by aggregating data from multiple services
     */
    @CircuitBreaker(name = "progressReport", fallbackMethod = "getProgressReportFallback")
    public ProgressReportDTO getProgressReport(String userId) {
        logger.info("Generating progress report for user: {}", userId);

        ProgressReportDTO report = new ProgressReportDTO();
        report.setUserId(userId);

        // Get goals from Goal Service
        List<GoalResponseDTO> goals = goalService.getGoalsByUserId(userId);
        report.setGoals(goals);

        // Get workout data from Workout Service via Feign Client
        List<WorkoutSessionDTO> workouts = workoutServiceClient.getWorkoutsByUser(userId);
        ProgressReportDTO.WorkoutSummary workoutSummary = calculateWorkoutSummary(workouts);
        report.setWorkoutSummary(workoutSummary);

        // Get weight data from Body Metrics Service via Feign Client
        List<WeightEntryDTO> weightHistory = bodyMetricsServiceClient.getWeightHistory(userId);
        ProgressReportDTO.WeightSummary weightSummary = calculateWeightSummary(weightHistory);
        report.setWeightSummary(weightSummary);

        // Calculate overall progress
        String overallProgress = calculateOverallProgress(goals, workoutSummary, weightSummary);
        report.setOverallProgress(overallProgress);

        return report;
    }

    /**
     * Fallback method for circuit breaker
     */
    public ProgressReportDTO getProgressReportFallback(String userId, Exception e) {
        logger.error("Failed to generate progress report. Using fallback.", e);

        ProgressReportDTO report = new ProgressReportDTO();
        report.setUserId(userId);
        report.setOverallProgress("Progress report temporarily unavailable. Please try again later.");

        // Still try to get goals from local database
        try {
            List<GoalResponseDTO> goals = goalService.getGoalsByUserId(userId);
            report.setGoals(goals);
        } catch (Exception ex) {
            logger.error("Failed to get goals in fallback", ex);
        }

        return report;
    }

    /**
     * Calculate workout summary
     */
    private ProgressReportDTO.WorkoutSummary calculateWorkoutSummary(List<WorkoutSessionDTO> workouts) {
        ProgressReportDTO.WorkoutSummary summary = new ProgressReportDTO.WorkoutSummary();
        summary.setTotalWorkouts(workouts.size());

        double totalVolume = workouts.stream()
                .mapToDouble(w -> w.getTotalVolume() != null ? w.getTotalVolume() : 0.0)
                .sum();
        summary.setTotalVolume(totalVolume);

        // Personal records would require additional API call
        summary.setPersonalRecords(0);

        return summary;
    }

    /**
     * Calculate weight summary
     */
    private ProgressReportDTO.WeightSummary calculateWeightSummary(List<WeightEntryDTO> weightHistory) {
        ProgressReportDTO.WeightSummary summary = new ProgressReportDTO.WeightSummary();

        if (weightHistory.isEmpty()) {
            summary.setCurrentWeight(0.0);
            summary.setWeightChange(0.0);
            summary.setTrend("No data");
            return summary;
        }

        WeightEntryDTO latest = weightHistory.get(0);
        summary.setCurrentWeight(latest.getWeight());
        summary.setWeightChange(latest.getWeightChange() != null ? latest.getWeightChange() : 0.0);

        String trend = latest.getWeightChange() != null && latest.getWeightChange() < 0 ? 
                       "Decreasing" : "Increasing";
        summary.setTrend(trend);

        return summary;
    }

    /**
     * Calculate overall progress message
     */
    private String calculateOverallProgress(List<GoalResponseDTO> goals, 
                                          ProgressReportDTO.WorkoutSummary workoutSummary,
                                          ProgressReportDTO.WeightSummary weightSummary) {
        
        long completedGoals = goals.stream()
                .filter(g -> "COMPLETED".equals(g.getStatus()))
                .count();

        return String.format("You have completed %d out of %d goals. " +
                           "Total workouts: %d. Keep pushing forward!",
                           completedGoals, goals.size(), workoutSummary.getTotalWorkouts());
    }
}

