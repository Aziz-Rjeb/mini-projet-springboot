package com.fittrack.metrics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Body Metrics Service - Manages weight, body measurements, and daily metrics
 */
@SpringBootApplication
@EnableDiscoveryClient
public class BodyMetricsServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BodyMetricsServiceApplication.class, args);
    }
}

