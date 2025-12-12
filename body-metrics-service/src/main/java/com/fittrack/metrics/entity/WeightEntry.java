package com.fittrack.metrics.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * WeightEntry Entity - Tracks user weight over time
 */
@Entity
@Table(name = "weight_entries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeightEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(nullable = false)
    private Double weight; // Weight in kg

    @Column(nullable = false)
    private LocalDateTime date;

    private String notes;

    @Column(name = "weight_change")
    private Double weightChange; // Change from previous entry

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}

