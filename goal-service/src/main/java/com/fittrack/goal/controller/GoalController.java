package com.fittrack.goal.controller;

import com.fittrack.goal.dto.GoalRequestDTO;
import com.fittrack.goal.dto.GoalResponseDTO;
import com.fittrack.goal.dto.ProgressReportDTO;
import com.fittrack.goal.service.GoalService;
import com.fittrack.goal.service.ProgressReportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for goal operations
 */
@RestController
@RequestMapping("/api/goals")
public class GoalController {

    @Autowired
    private GoalService goalService;

    @Autowired
    private ProgressReportService progressReportService;

    /**
     * Create new fitness goal
     * POST /api/goals
     */
    @PostMapping
    public ResponseEntity<GoalResponseDTO> createGoal(@Valid @RequestBody GoalRequestDTO request) {
        GoalResponseDTO response = goalService.createGoal(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get goals by user ID
     * GET /api/goals/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<GoalResponseDTO>> getGoalsByUser(@PathVariable String userId) {
        List<GoalResponseDTO> goals = goalService.getGoalsByUserId(userId);
        return ResponseEntity.ok(goals);
    }

    /**
     * Get goal by ID
     * GET /api/goals/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<GoalResponseDTO> getGoalById(@PathVariable Long id) {
        GoalResponseDTO goal = goalService.getGoalById(id);
        return ResponseEntity.ok(goal);
    }

    /**
     * Update goal progress
     * PUT /api/goals/{id}/progress
     */
    @PutMapping("/{id}/progress")
    public ResponseEntity<GoalResponseDTO> updateGoalProgress(
            @PathVariable Long id,
            @RequestBody Map<String, Double> request) {
        
        Double currentValue = request.get("currentValue");
        GoalResponseDTO response = goalService.updateGoalProgress(id, currentValue);
        return ResponseEntity.ok(response);
    }

    /**
     * Get combined progress report using Feign Clients
     * GET /api/goals/progress-report/{userId}
     */
    @GetMapping("/progress-report/{userId}")
    public ResponseEntity<ProgressReportDTO> getProgressReport(@PathVariable String userId) {
        ProgressReportDTO report = progressReportService.getProgressReport(userId);
        return ResponseEntity.ok(report);
    }

    /**
     * Health check
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Goal Service is running");
    }
}

