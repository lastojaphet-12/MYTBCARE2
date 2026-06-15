package com.laston.medication_monitoring_system.schedules.service;

import com.laston.medication_monitoring_system.schedules.dto.ScheduleRequest;
import com.laston.medication_monitoring_system.schedules.entity.MedicationSchedule;
import java.util.List;
import java.util.UUID;

public interface MedicationScheduleService {
    MedicationSchedule createSchedule(ScheduleRequest request);
    MedicationSchedule getScheduleById(UUID id);
    List<MedicationSchedule> getAllSchedules();
    List<MedicationSchedule> getSchedulesByMedicationId(UUID medicationId);
    MedicationSchedule updateSchedule(UUID id, ScheduleRequest request);
    void deleteSchedule(UUID id);
}
