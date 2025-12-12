package com.fittrack.goal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO for combined progress report from multiple services
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgressReportDTO {

    private String userId;
    private List<GoalResponseDTO> goals;
    private WorkoutSummary workoutSummary;
    private WeightSummary weightSummary;
    private String overallProgress;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkoutSummary {
        private Integer totalWorkouts;
        private Double totalVolume;
        private Integer personalRecords;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WeightSummary {
        private Double currentWeight;
        private Double weightChange;
        private String trend;
    }
}

