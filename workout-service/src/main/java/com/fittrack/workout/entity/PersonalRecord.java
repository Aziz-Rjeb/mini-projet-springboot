package com.fittrack.workout.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * PersonalRecord Entity - Tracks user's personal best for each exercise
 */
@Entity
@Table(name = "personal_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Column(name = "max_weight", nullable = false)
    private Double maxWeight; // Maximum weight lifted in kg

    @Column(name = "max_reps")
    private Integer maxReps; // Maximum reps at max weight

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(name = "previous_record")
    private Double previousRecord; // Previous best for tracking progress
}

