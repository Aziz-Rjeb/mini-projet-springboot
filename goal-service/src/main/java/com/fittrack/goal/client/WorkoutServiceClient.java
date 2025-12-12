package com.fittrack.goal.client;

import com.fittrack.goal.dto.WorkoutSessionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * Feign Client for Workout Service
 */
@FeignClient(name = "workout-service", fallback = WorkoutServiceClientFallback.class)
public interface WorkoutServiceClient {

    @GetMapping("/api/workouts/user/{userId}")
    List<WorkoutSessionDTO> getWorkoutsByUser(@PathVariable("userId") String userId);
}

