package com.fittrack.workout.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for creating a workout session
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutSessionRequestDTO {

    @NotNull(message = "User ID is required")
    private String userId;

    @NotNull(message = "Date is required")
    private LocalDateTime date;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 minute")
    private Integer duration;

    private String notes;
}

