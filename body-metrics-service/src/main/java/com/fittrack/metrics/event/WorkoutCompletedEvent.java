package com.fittrack.metrics.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Kafka Event - Received from Workout Service
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutCompletedEvent {

    private Long workoutId;
    private String userId;
    private Double totalVolume;
    private Integer duration;
    private LocalDateTime date;
    private String eventType;
}

