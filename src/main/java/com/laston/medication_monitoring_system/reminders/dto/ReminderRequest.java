package com.laston.medication_monitoring_system.reminders.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalTime;
import java.util.UUID;

public record ReminderRequest(
        @NotNull(message = "Reminder time is required") LocalTime reminderTime,
        @NotNull(message = "Prescription ID is required") UUID prescriptionId
) {}
