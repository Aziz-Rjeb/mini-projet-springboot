package com.fittrack.goal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for creating fitness goal
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GoalRequestDTO {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Goal type is required")
    private String type;

    @NotNull(message = "Target value is required")
    private Double targetValue;

    private Double currentValue;

    @NotNull(message = "Deadline is required")
    private LocalDate deadline;

    private String description;
}

