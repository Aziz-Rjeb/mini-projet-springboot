package com.fittrack.metrics.controller;

import com.fittrack.metrics.dto.WeightEntryRequestDTO;
import com.fittrack.metrics.dto.WeightEntryResponseDTO;
import com.fittrack.metrics.service.WeightService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for weight tracking
 */
@RestController
@RequestMapping("/api/weight")
public class WeightController {

    @Autowired
    private WeightService weightService;

    /**
     * Log weight entry
     * POST /api/weight
     */
    @PostMapping
    public ResponseEntity<WeightEntryResponseDTO> logWeight(@Valid @RequestBody WeightEntryRequestDTO request) {
        WeightEntryResponseDTO response = weightService.logWeight(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get weight history by user ID
     * GET /api/weight/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WeightEntryResponseDTO>> getWeightHistory(@PathVariable String userId) {
        List<WeightEntryResponseDTO> history = weightService.getWeightHistory(userId);
        return ResponseEntity.ok(history);
    }

    /**
     * Get weight entry by ID
     * GET /api/weight/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<WeightEntryResponseDTO> getWeightById(@PathVariable Long id) {
        WeightEntryResponseDTO entry = weightService.getWeightById(id);
        return ResponseEntity.ok(entry);
    }

    /**
     * Health check
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Weight Service is running");
    }
}

