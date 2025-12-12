package com.fittrack.metrics.controller;

import com.fittrack.metrics.entity.BodyMeasurement;
import com.fittrack.metrics.service.BodyMeasurementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for body measurements
 */
@RestController
@RequestMapping("/api/measurements")
public class BodyMeasurementController {

    @Autowired
    private BodyMeasurementService bodyMeasurementService;

    /**
     * Log body measurement
     * POST /api/measurements
     */
    @PostMapping
    public ResponseEntity<BodyMeasurement> logMeasurement(@RequestBody BodyMeasurement measurement) {
        BodyMeasurement saved = bodyMeasurementService.logMeasurement(measurement);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * Get measurements by user ID
     * GET /api/measurements/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BodyMeasurement>> getMeasurementsByUser(@PathVariable String userId) {
        List<BodyMeasurement> measurements = bodyMeasurementService.getMeasurementsByUserId(userId);
        return ResponseEntity.ok(measurements);
    }

    /**
     * Get measurement by ID
     * GET /api/measurements/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<BodyMeasurement> getMeasurementById(@PathVariable Long id) {
        BodyMeasurement measurement = bodyMeasurementService.getMeasurementById(id);
        return ResponseEntity.ok(measurement);
    }
}

