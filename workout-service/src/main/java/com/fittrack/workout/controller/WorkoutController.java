package com.fittrack.workout.controller;

import com.fittrack.workout.dto.ExerciseSetDTO;
import com.fittrack.workout.dto.WorkoutSessionRequestDTO;
import com.fittrack.workout.dto.WorkoutSessionResponseDTO;
import com.fittrack.workout.service.WorkoutService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for workout operations
 */
@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    @Autowired
    private WorkoutService workoutService;

    /**
     * Create new workout session
     * POST /api/workouts
     */
    @PostMapping
    public ResponseEntity<WorkoutSessionResponseDTO> createWorkout(
            @Valid @RequestBody WorkoutSessionRequestDTO request) {
        WorkoutSessionResponseDTO response = workoutService.createWorkoutSession(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Add exercise set to workout
     * POST /api/workouts/{id}/sets
     */
    @PostMapping("/{id}/sets")
    public ResponseEntity<WorkoutSessionResponseDTO> addExerciseSet(
            @PathVariable Long id,
            @Valid @RequestBody ExerciseSetDTO setDTO) {
        WorkoutSessionResponseDTO response = workoutService.addExerciseSet(id, setDTO);
        return ResponseEntity.ok(response);
    }

    /**
     * Get workouts by user ID
     * GET /api/workouts/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WorkoutSessionResponseDTO>> getWorkoutsByUser(@PathVariable String userId) {
        List<WorkoutSessionResponseDTO> workouts = workoutService.getWorkoutsByUserId(userId);
        return ResponseEntity.ok(workouts);
    }

    /**
     * Get workout by ID
     * GET /api/workouts/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkoutSessionResponseDTO> getWorkoutById(@PathVariable Long id) {
        WorkoutSessionResponseDTO workout = workoutService.getWorkoutById(id);
        return ResponseEntity.ok(workout);
    }

    /**
     * Health check
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Workout Service is running");
    }
}

