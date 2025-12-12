package com.fittrack.metrics.service;

import com.fittrack.metrics.entity.BodyMeasurement;
import com.fittrack.metrics.repository.BodyMeasurementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service for body measurement operations
 */
@Service
public class BodyMeasurementService {

    @Autowired
    private BodyMeasurementRepository bodyMeasurementRepository;

    /**
     * Log body measurement
     */
    public BodyMeasurement logMeasurement(BodyMeasurement measurement) {
        measurement.setCreatedAt(LocalDateTime.now());
        return bodyMeasurementRepository.save(measurement);
    }

    /**
     * Get measurements by user ID
     */
    public List<BodyMeasurement> getMeasurementsByUserId(String userId) {
        return bodyMeasurementRepository.findByUserIdOrderByDateDesc(userId);
    }

    /**
     * Get measurement by ID
     */
    public BodyMeasurement getMeasurementById(Long id) {
        return bodyMeasurementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Body measurement not found"));
    }
}

