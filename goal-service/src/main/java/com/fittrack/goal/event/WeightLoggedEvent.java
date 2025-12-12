package com.fittrack.goal.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Kafka Event - Received from Body Metrics Service
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeightLoggedEvent {

    private String userId;
    private Double weight;
    private LocalDateTime date;
    private Double change;
    private String eventType;
}

