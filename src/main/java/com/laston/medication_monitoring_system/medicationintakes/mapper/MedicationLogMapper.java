package com.laston.medication_monitoring_system.medicationintakes.mapper;

import com.laston.medication_monitoring_system.medicationintakes.dto.MedicationLogRequest;
import com.laston.medication_monitoring_system.medicationintakes.dto.MedicationLogResponse;
import com.laston.medication_monitoring_system.medicationintakes.entity.MedicationLog;
import org.springframework.stereotype.Component;

@Component
public class MedicationLogMapper {

    public MedicationLog toEntity(MedicationLogRequest request) {
        if (request == null) return null;
        MedicationLog entity = new MedicationLog();
        entity.setPatientId(request.patientId());
        entity.setMedicationId(request.medicationId());
        entity.setScheduleId(request.scheduleId());
        entity.setNotes(request.notes());
        return entity;
    }

    public MedicationLogResponse toDto(MedicationLog entity) {
        if (entity == null) return null;
        return new MedicationLogResponse(
                entity.getId(),
                entity.getLogId(),
                entity.getPatientId(),
                entity.getMedicationId(),
                entity.getScheduleId(),
                entity.getStatus(),
                entity.isTaken(),
                entity.getTakenAt(),
                entity.getNotes(),
                entity.getLoggedAt()
        );
    }
}
