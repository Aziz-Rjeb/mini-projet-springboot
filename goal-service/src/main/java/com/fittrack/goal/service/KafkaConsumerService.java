package com.fittrack.goal.service;

import com.fittrack.goal.entity.WeeklySummary;
import com.fittrack.goal.event.PersonalRecordAchievedEvent;
import com.fittrack.goal.event.WeightLoggedEvent;
import com.fittrack.goal.event.WorkoutCompletedEvent;
import com.fittrack.goal.repository.WeeklySummaryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.Optional;

/**
 * Service for consuming Kafka events and updating goal progress
 */
@Service
public class KafkaConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);

    @Autowired
    private WeeklySummaryRepository weeklySummaryRepository;

    @Autowired
    private GoalService goalService;

    /**
     * Listen for workout completed events
     */
    @KafkaListener(topics = "workout-completed", groupId = "goal-service")
    public void handleWorkoutCompleted(WorkoutCompletedEvent event) {
        logger.info("Received workout completed event: {}", event);

        try {
            // Update weekly summary
            LocalDate weekStart = event.getDate().toLocalDate()
                    .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

            Optional<WeeklySummary> existingSummary = weeklySummaryRepository
                    .findByUserIdAndWeekStart(event.getUserId(), weekStart);

            if (existingSummary.isPresent()) {
                WeeklySummary summary = existingSummary.get();
                summary.setTotalWorkouts(summary.getTotalWorkouts() + 1);
                summary.setTotalVolume(summary.getTotalVolume() + event.getTotalVolume());
                summary.setUpdatedAt(LocalDateTime.now());
                weeklySummaryRepository.save(summary);
                logger.info("Updated weekly summary for user: {}", event.getUserId());
            } else {
                WeeklySummary newSummary = new WeeklySummary();
                newSummary.setUserId(event.getUserId());
                newSummary.setWeekStart(weekStart);
                newSummary.setTotalWorkouts(1);
                newSummary.setTotalVolume(event.getTotalVolume());
                weeklySummaryRepository.save(newSummary);
                logger.info("Created new weekly summary for user: {}", event.getUserId());
            }

            // Update related goals
            goalService.updateGoalsBasedOnWorkout(event);

        } catch (Exception e) {
            logger.error("Error processing workout completed event", e);
        }
    }

    /**
     * Listen for weight logged events
     */
    @KafkaListener(topics = "weight-logged", groupId = "goal-service")
    public void handleWeightLogged(WeightLoggedEvent event) {
        logger.info("Received weight logged event: {}", event);

        try {
            // Update related weight goals
            goalService.updateGoalsBasedOnWeight(event);
        } catch (Exception e) {
            logger.error("Error processing weight logged event", e);
        }
    }

    /**
     * Listen for personal record achieved events
     */
    @KafkaListener(topics = "personal-record-achieved", groupId = "goal-service")
    public void handlePersonalRecordAchieved(PersonalRecordAchievedEvent event) {
        logger.info("Received personal record achieved event: {}", event);

        try {
            // Update related strength goals
            goalService.updateGoalsBasedOnPersonalRecord(event);
        } catch (Exception e) {
            logger.error("Error processing personal record achieved event", e);
        }
    }
}

