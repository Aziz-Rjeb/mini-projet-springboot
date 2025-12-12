package com.fittrack.goal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for weight entry data from Body Metrics Service
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeightEntryDTO {

    private Long id;
    private String userId;
    private Double weight;
    private LocalDateTime date;
    private Double weightChange;
}

