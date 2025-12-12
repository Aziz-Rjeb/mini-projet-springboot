package com.fittrack.goal.client;

import com.fittrack.goal.dto.WeightEntryDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Fallback implementation for Body Metrics Service Client (Circuit Breaker)
 */
@Component
public class BodyMetricsServiceClientFallback implements BodyMetricsServiceClient {

    private static final Logger logger = LoggerFactory.getLogger(BodyMetricsServiceClientFallback.class);

    @Override
    public List<WeightEntryDTO> getWeightHistory(String userId) {
        logger.warn("Body Metrics Service is unavailable. Returning empty weight history.");
        return new ArrayList<>();
    }
}

