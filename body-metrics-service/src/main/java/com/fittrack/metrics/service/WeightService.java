package com.fittrack.metrics.service;

import com.fittrack.metrics.dto.WeightEntryRequestDTO;
import com.fittrack.metrics.dto.WeightEntryResponseDTO;
import com.fittrack.metrics.entity.WeightEntry;
import com.fittrack.metrics.event.WeightLoggedEvent;
import com.fittrack.metrics.repository.WeightEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service for weight tracking operations
 */
@Service
public class WeightService {

    @Autowired
    private WeightEntryRepository weightEntryRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    /**
     * Log a weight entry
     */
    public WeightEntryResponseDTO logWeight(WeightEntryRequestDTO request) {
        // Get previous weight for calculating change
        Optional<WeightEntry> previousEntry = weightEntryRepository
                .findFirstByUserIdOrderByDateDesc(request.getUserId());

        WeightEntry entry = new WeightEntry();
        entry.setUserId(request.getUserId());
        entry.setWeight(request.getWeight());
        entry.setDate(request.getDate());
        entry.setNotes(request.getNotes());
        entry.setCreatedAt(LocalDateTime.now());

        if (previousEntry.isPresent()) {
            double change = request.getWeight() - previousEntry.get().getWeight();
            entry.setWeightChange(change);
        } else {
            entry.setWeightChange(0.0);
        }

        entry = weightEntryRepository.save(entry);

        // Publish weight logged event
        publishWeightLoggedEvent(entry);

        return convertToResponseDTO(entry);
    }

    /**
     * Get weight history by user ID
     */
    public List<WeightEntryResponseDTO> getWeightHistory(String userId) {
        List<WeightEntry> entries = weightEntryRepository.findByUserIdOrderByDateDesc(userId);
        return entries.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get weight entry by ID
     */
    public WeightEntryResponseDTO getWeightById(Long id) {
        WeightEntry entry = weightEntryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Weight entry not found"));
        return convertToResponseDTO(entry);
    }

    /**
     * Publish weight logged event to Kafka
     */
    private void publishWeightLoggedEvent(WeightEntry entry) {
        WeightLoggedEvent event = new WeightLoggedEvent();
        event.setUserId(entry.getUserId());
        event.setWeight(entry.getWeight());
        event.setDate(entry.getDate());
        event.setChange(entry.getWeightChange());
        kafkaProducerService.publishWeightLogged(event);
    }

    /**
     * Convert entity to response DTO
     */
    private WeightEntryResponseDTO convertToResponseDTO(WeightEntry entry) {
        WeightEntryResponseDTO dto = new WeightEntryResponseDTO();
        dto.setId(entry.getId());
        dto.setUserId(entry.getUserId());
        dto.setWeight(entry.getWeight());
        dto.setDate(entry.getDate());
        dto.setNotes(entry.getNotes());
        dto.setWeightChange(entry.getWeightChange());
        dto.setCreatedAt(entry.getCreatedAt());
        return dto;
    }
}

