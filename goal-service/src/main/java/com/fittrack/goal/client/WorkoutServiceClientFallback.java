package com.fittrack.goal.client;

import com.fittrack.goal.dto.WorkoutSessionDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Fallback implementation for Workout Service Client (Circuit Breaker)
 */
@Component
public class WorkoutServiceClientFallback implements WorkoutServiceClient {

    private static final Logger logger = LoggerFactory.getLogger(WorkoutServiceClientFallback.class);

    @Override
    public List<WorkoutSessionDTO> getWorkoutsByUser(String userId) {
        logger.warn("Workout Service is unavailable. Returning empty workout list.");
        return new ArrayList<>();
    }
}

