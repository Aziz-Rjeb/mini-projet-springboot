package com.fittrack.metrics.service;

import com.fittrack.metrics.event.WeightLoggedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Service for publishing events to Kafka
 */
@Service
public class KafkaProducerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    private static final String WEIGHT_LOGGED_TOPIC = "weight-logged";

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish weight logged event
     */
    public void publishWeightLogged(WeightLoggedEvent event) {
        logger.info("Publishing weight logged event: {}", event);
        kafkaTemplate.send(WEIGHT_LOGGED_TOPIC, event);
    }
}

