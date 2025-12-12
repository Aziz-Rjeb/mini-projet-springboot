package com.fittrack.goal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for fitness goal response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GoalResponseDTO {

    private Long id;
    private String userId;
    private String type;
    private Double targetValue;
    private Double currentValue;
    private LocalDate deadline;
    private String status;
    private String description;
    private Double progressPercentage;
}

