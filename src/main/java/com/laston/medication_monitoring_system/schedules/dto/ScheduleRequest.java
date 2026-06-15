package com.laston.medication_monitoring_system.schedules.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.UUID;

@Setter
@Getter
public class ScheduleRequest {

    // Getters and Setters
    @NotNull(message = "Schedule ID is required.")
    private UUID scheduleId;

    @NotNull(message = "Scheduled time is required.")
    private LocalTime scheduledTime;

    @NotBlank(message = "Frequency is required.")
    private String frequency;

    private String daysOfWeek;

    private boolean reminderEnabled = true;

    @NotNull(message = "Associated medication ID is required.")
    private UUID medicationId;

    public ScheduleRequest() {}

    public ScheduleRequest(UUID scheduleId, LocalTime scheduledTime, String frequency,
                           String daysOfWeek, boolean reminderEnabled, UUID medicationId) {
        this.scheduleId = scheduleId;
        this.scheduledTime = scheduledTime;
        this.frequency = frequency;
        this.daysOfWeek = daysOfWeek;
        this.reminderEnabled = reminderEnabled;
        this.medicationId = medicationId;
    }

}
