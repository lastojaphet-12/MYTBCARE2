package com.laston.medication_monitoring_system.schedules.service;

import com.laston.medication_monitoring_system.schedules.dto.ScheduleRequest;
import com.laston.medication_monitoring_system.schedules.entity.MedicationSchedule;
import com.laston.medication_monitoring_system.schedules.repository.MedicationScheduleRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class MedicationScheduleServiceImpl implements MedicationScheduleService {

    private final MedicationScheduleRepository scheduleRepository;

    public MedicationScheduleServiceImpl(MedicationScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public MedicationSchedule createSchedule(ScheduleRequest request) {
        MedicationSchedule schedule = new MedicationSchedule(
                request.getScheduleId(),
                request.getScheduledTime(),
                request.getFrequency(),
                request.getDaysOfWeek(),
                request.isReminderEnabled(),
                request.getMedicationId()
        );
        return scheduleRepository.save(schedule);
    }

    @Override
    public MedicationSchedule getScheduleById(UUID id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medication schedule not found for ID: " + id));
    }

    @Override
    public List<MedicationSchedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    @Override
    public List<MedicationSchedule> getSchedulesByMedicationId(UUID medicationId) {
        return scheduleRepository.findByMedicationId(medicationId);
    }

    @Override
    public MedicationSchedule updateSchedule(UUID id, ScheduleRequest request) {
        MedicationSchedule schedule = getScheduleById(id);

        schedule.setScheduledTime(request.getScheduledTime());
        schedule.setFrequency(request.getFrequency());
        schedule.setDaysOfWeek(request.getDaysOfWeek());
        schedule.setReminderEnabled(request.isReminderEnabled());
        schedule.setMedicationId(request.getMedicationId());

        return scheduleRepository.save(schedule);
    }

    @Override
    public void deleteSchedule(UUID id) {
        MedicationSchedule schedule = getScheduleById(id);
        scheduleRepository.delete(schedule);
    }
}
