package com.fittrack.goal.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * WeeklySummary Entity - Aggregates weekly fitness data
 */
@Entity
@Table(name = "weekly_summaries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeeklySummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "week_start", nullable = false)
    private LocalDate weekStart;

    @Column(name = "total_workouts")
    private Integer totalWorkouts = 0;

    @Column(name = "total_volume")
    private Double totalVolume = 0.0;

    @Column(name = "avg_weight")
    private Double avgWeight;

    @Column(name = "weight_change")
    private Double weightChange;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();
}

