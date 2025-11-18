package com.server.bjutdog.dto.workout;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WorkoutSummaryDTO {
    private int todaySteps;
    private int todayMinutes;
    private int todayCorrect;
    private int todayIncorrect;
    private double correctRate;
    private int restingHeartRate;
    private int avgHeartRate;
    private int trainingLoad;
}

