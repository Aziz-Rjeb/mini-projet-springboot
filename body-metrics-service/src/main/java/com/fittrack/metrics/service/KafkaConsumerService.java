package com.fittrack.metrics.service;

import com.fittrack.metrics.entity.DailyMetrics;
import com.fittrack.metrics.event.WorkoutCompletedEvent;
import com.fittrack.metrics.repository.DailyMetricsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Service for consuming Kafka events
 */
@Service
public class KafkaConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);

    @Autowired
    private DailyMetricsRepository dailyMetricsRepository;

    /**
     * Listen for workout completed events to calculate calories
     */
    @KafkaListener(topics = "workout-completed", groupId = "body-metrics-service")
    public void handleWorkoutCompleted(WorkoutCompletedEvent event) {
        logger.info("Received workout completed event: {}", event);

        try {
            // Simple calorie calculation based on duration
            // More sophisticated calculation could be implemented
            int caloriesBurned = event.getDuration() * 5; // 5 calories per minute

            // Update daily metrics
            Optional<DailyMetrics> existingMetrics = dailyMetricsRepository
                    .findByUserIdAndDate(event.getUserId(), event.getDate().toLocalDate());

            if (existingMetrics.isPresent()) {
                DailyMetrics metrics = existingMetrics.get();
                metrics.setCalories((metrics.getCalories() != null ? metrics.getCalories() : 0) + caloriesBurned);
                dailyMetricsRepository.save(metrics);
                logger.info("Updated daily metrics with {} calories", caloriesBurned);
            } else {
                DailyMetrics newMetrics = new DailyMetrics();
                newMetrics.setUserId(event.getUserId());
                newMetrics.setDate(event.getDate().toLocalDate());
                newMetrics.setCalories(caloriesBurned);
                newMetrics.setCreatedAt(LocalDateTime.now());
                dailyMetricsRepository.save(newMetrics);
                logger.info("Created new daily metrics with {} calories", caloriesBurned);
            }
        } catch (Exception e) {
            logger.error("Error processing workout completed event", e);
        }
    }
}

