package com.fittrack.goal.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.YearMonth;

/**
 * MonthlySummary Entity - Aggregates monthly fitness data
 */
@Entity
@Table(name = "monthly_summaries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MonthlySummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(nullable = false)
    private String month; // Format: YYYY-MM

    @Column(name = "progress_percentage")
    private Double progressPercentage;

    @Column(name = "total_workouts")
    private Integer totalWorkouts = 0;

    @Column(name = "achievements")
    private String achievements; // JSON or comma-separated

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();
}

