package com.laston.medication_monitoring_system.reminders.mapper;

import com.laston.medication_monitoring_system.reminders.dto.ReminderRequest;
import com.laston.medication_monitoring_system.reminders.dto.ReminderResponse;
import com.laston.medication_monitoring_system.reminders.entity.Reminder;
import org.springframework.stereotype.Component;

@Component
public class ReminderMapper {

    public Reminder toEntity(ReminderRequest request) {
        if (request == null) return null;
        Reminder entity = new Reminder();
        entity.setReminderTime(request.reminderTime());
        entity.setPrescriptionId(request.prescriptionId());
        entity.setSent(false); // Default to unsent on creation
        return entity;
    }

    public ReminderResponse toDto(Reminder entity) {
        if (entity == null) return null;
        return new ReminderResponse(
                entity.getId(),
                entity.getReminderTime(),
                entity.isSent(),
                entity.getPrescriptionId() // Added missing () here
        );
    }

}
