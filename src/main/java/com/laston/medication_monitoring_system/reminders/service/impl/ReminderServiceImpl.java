package com.laston.medication_monitoring_system.reminders.service.impl;

import com.laston.medication_monitoring_system.reminders.dto.ReminderRequest;
import com.laston.medication_monitoring_system.reminders.dto.ReminderResponse;
import com.laston.medication_monitoring_system.reminders.entity.Reminder;
import com.laston.medication_monitoring_system.reminders.mapper.ReminderMapper;
import com.laston.medication_monitoring_system.reminders.repository.ReminderRepository;
import com.laston.medication_monitoring_system.reminders.service.ReminderService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReminderServiceImpl implements ReminderService {

    private final ReminderRepository reminderRepository;
    private final ReminderMapper reminderMapper;

    public ReminderServiceImpl(ReminderRepository reminderRepository, ReminderMapper reminderMapper) {
        this.reminderRepository = reminderRepository;
        this.reminderMapper = reminderMapper;
    }

    @Override
    public ReminderResponse createReminder(ReminderRequest request) {
        Reminder reminder = reminderMapper.toEntity(request);
        return reminderMapper.toDto(reminderRepository.save(reminder));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReminderResponse> getRemindersByPrescription(UUID prescriptionId) {
        return reminderRepository.findByPrescriptionId(prescriptionId)
                .stream()
                .map(reminderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void updateReminderStatus(UUID id, boolean sent) {
        Reminder reminder = reminderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reminder not found with id: " + id));
        reminder.setSent(sent);
        reminderRepository.save(reminder);
    }
}
