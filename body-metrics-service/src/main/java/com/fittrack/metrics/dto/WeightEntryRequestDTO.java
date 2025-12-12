package com.fittrack.metrics.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for weight entry request
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeightEntryRequestDTO {

    @NotNull(message = "User ID is required")
    private String userId;

    @NotNull(message = "Weight is required")
    @Min(value = 1, message = "Weight must be positive")
    private Double weight;

    @NotNull(message = "Date is required")
    private LocalDateTime date;

    private String notes;
}

