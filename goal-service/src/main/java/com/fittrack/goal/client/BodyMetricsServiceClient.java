package com.fittrack.goal.client;

import com.fittrack.goal.dto.WeightEntryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * Feign Client for Body Metrics Service
 */
@FeignClient(name = "body-metrics-service", fallback = BodyMetricsServiceClientFallback.class)
public interface BodyMetricsServiceClient {

    @GetMapping("/api/weight/user/{userId}")
    List<WeightEntryDTO> getWeightHistory(@PathVariable("userId") String userId);
}

