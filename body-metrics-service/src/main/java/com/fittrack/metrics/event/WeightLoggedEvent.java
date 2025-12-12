package com.fittrack.metrics.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Kafka Event - Published when weight is logged
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeightLoggedEvent {

    private String userId;
    private Double weight;
    private LocalDateTime date;
    private Double change;
    private String eventType = "WEIGHT_LOGGED";
}

