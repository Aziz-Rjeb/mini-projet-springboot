package com.fittrack.goal.event;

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
public class PersonalRecordAchievedEvent {

    private String userId;
    private Long exerciseId;
    private String exerciseName;
    private Double newRecord;
    private Double previousRecord;
    private LocalDateTime date;
    private String eventType;
}

