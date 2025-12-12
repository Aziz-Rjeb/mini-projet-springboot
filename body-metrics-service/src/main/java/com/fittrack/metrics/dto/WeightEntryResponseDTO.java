package com.fittrack.metrics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for weight entry response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeightEntryResponseDTO {

    private Long id;
    private String userId;
    private Double weight;
    private LocalDateTime date;
    private String notes;
    private Double weightChange;
    private LocalDateTime createdAt;
}

