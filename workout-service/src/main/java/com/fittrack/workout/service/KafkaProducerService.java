package com.fittrack.workout.service;

import com.fittrack.workout.event.PersonalRecordAchievedEvent;
import com.fittrack.workout.event.WorkoutCompletedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Service for publishing events to Kafka
 */
@Service
public class KafkaProducerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    private static final String WORKOUT_COMPLETED_TOPIC = "workout-completed";
    private static final String PERSONAL_RECORD_TOPIC = "personal-record-achieved";

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish workout completed event
     */
    public void publishWorkoutCompleted(WorkoutCompletedEvent event) {
        logger.info("Publishing workout completed event: {}", event);
        kafkaTemplate.send(WORKOUT_COMPLETED_TOPIC, event);
    }

    /**
     * Publish personal record achieved event
     */
    public void publishPersonalRecordAchieved(PersonalRecordAchievedEvent event) {
        logger.info("Publishing personal record achieved event: {}", event);
        kafkaTemplate.send(PERSONAL_RECORD_TOPIC, event);
    }
}

