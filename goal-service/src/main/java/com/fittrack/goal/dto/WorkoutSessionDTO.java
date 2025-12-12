package com.fittrack.goal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for workout session data from Workout Service
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutSessionDTO {

    private Long id;
    private String userId;
    private LocalDateTime date;
    private Integer duration;
    private Double totalVolume;
}

