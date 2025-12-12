package com.fittrack.workout.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Exercise Entity - Represents a type of exercise
 */
@Entity
@Table(name = "exercises")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category; // Strength, Cardio, Flexibility

    @Column(name = "muscle_group")
    private String muscleGroup; // Chest, Back, Legs, Arms, Shoulders, Core

    private String equipment; // Barbell, Dumbbell, Machine, Bodyweight

    private String description;
}

