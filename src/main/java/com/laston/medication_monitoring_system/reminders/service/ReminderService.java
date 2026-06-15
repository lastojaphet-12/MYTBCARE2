package com.laston.medication_monitoring_system.reminders.service;

import com.laston.medication_monitoring_system.reminders.dto.ReminderRequest;
import com.laston.medication_monitoring_system.reminders.dto.ReminderResponse;
import java.util.List;
import java.util.UUID;

public interface ReminderService {
    ReminderResponse createReminder(ReminderRequest request);
    List<ReminderResponse> getRemindersByPrescription(UUID prescriptionId);
    void updateReminderStatus(UUID id, boolean sent);
}
