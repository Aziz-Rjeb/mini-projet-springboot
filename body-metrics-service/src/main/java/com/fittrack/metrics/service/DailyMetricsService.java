package com.fittrack.metrics.service;

import com.fittrack.metrics.entity.DailyMetrics;
import com.fittrack.metrics.repository.DailyMetricsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service for daily metrics operations
 */
@Service
public class DailyMetricsService {

    @Autowired
    private DailyMetricsRepository dailyMetricsRepository;

    /**
     * Log daily metrics
     */
    public DailyMetrics logDailyMetrics(DailyMetrics metrics) {
        metrics.setCreatedAt(LocalDateTime.now());
        return dailyMetricsRepository.save(metrics);
    }

    /**
     * Get daily metrics by user ID
     */
    public List<DailyMetrics> getDailyMetricsByUserId(String userId) {
        return dailyMetricsRepository.findByUserIdOrderByDateDesc(userId);
    }

    /**
     * Get daily metrics by ID
     */
    public DailyMetrics getDailyMetricsById(Long id) {
        return dailyMetricsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Daily metrics not found"));
    }
}

