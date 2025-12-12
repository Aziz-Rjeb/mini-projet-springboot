package com.fittrack.metrics.controller;

import com.fittrack.metrics.entity.DailyMetrics;
import com.fittrack.metrics.service.DailyMetricsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for daily metrics
 */
@RestController
@RequestMapping("/api/daily-metrics")
public class DailyMetricsController {

    @Autowired
    private DailyMetricsService dailyMetricsService;

    /**
     * Log daily metrics
     * POST /api/daily-metrics
     */
    @PostMapping
    public ResponseEntity<DailyMetrics> logDailyMetrics(@RequestBody DailyMetrics metrics) {
        DailyMetrics saved = dailyMetricsService.logDailyMetrics(metrics);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * Get daily metrics by user ID
     * GET /api/daily-metrics/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<DailyMetrics>> getDailyMetricsByUser(@PathVariable String userId) {
        List<DailyMetrics> metrics = dailyMetricsService.getDailyMetricsByUserId(userId);
        return ResponseEntity.ok(metrics);
    }

    /**
     * Get daily metrics by ID
     * GET /api/daily-metrics/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<DailyMetrics> getDailyMetricsById(@PathVariable Long id) {
        DailyMetrics metrics = dailyMetricsService.getDailyMetricsById(id);
        return ResponseEntity.ok(metrics);
    }
}

