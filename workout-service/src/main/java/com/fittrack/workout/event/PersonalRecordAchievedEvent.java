package com.fittrack.workout.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Kafka Event - Published when a personal record is achieved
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
    private String eventType = "PERSONAL_RECORD_ACHIEVED";
}

