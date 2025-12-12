package com.fittrack.workout.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for workout session response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutSessionResponseDTO {

    private Long id;
    private String userId;
    private LocalDateTime date;
    private Integer duration;
    private String notes;
    private Double totalVolume;
    private List<ExerciseSetDTO> exerciseSets;
    private LocalDateTime createdAt;
}

