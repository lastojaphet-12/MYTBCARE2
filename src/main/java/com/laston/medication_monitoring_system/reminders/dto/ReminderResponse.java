package com.laston.medication_monitoring_system.reminders.dto;

import java.time.LocalTime;
import java.util.UUID;

public record ReminderResponse(
        UUID id,
        LocalTime reminderTime,
        boolean sent,
        UUID prescriptionId
) {}
