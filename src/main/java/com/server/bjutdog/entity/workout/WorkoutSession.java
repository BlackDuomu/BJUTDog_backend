package com.server.bjutdog.entity.workout;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Mock workout session entity used before real sensor data is wired in.
 */
@Data
public class WorkoutSession {
    private Long id;
    private String type;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int durationMinutes;
    private int steps;
    private int avgHeartRate;
    private int correctMovements;
    private int incorrectMovements;
    private List<String> suggestions = new ArrayList<>();
}

