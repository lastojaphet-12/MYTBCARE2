package com.laston.medication_monitoring_system.symptoms.mapper;

import com.laston.medication_monitoring_system.symptoms.dto.SymptomRequest;
import com.laston.medication_monitoring_system.symptoms.dto.SymptomResponse;
import com.laston.medication_monitoring_system.symptoms.entity.SymptomLog;
import org.springframework.stereotype.Component;

@Component
public class SymptomMapper {

    public SymptomLog toEntity(SymptomRequest request) {
        if (request == null) return null;
        SymptomLog entity = new SymptomLog();
        entity.setPatientId(request.patientId());
        entity.setDescription(request.description());
        entity.setSeverityLevel(request.severityLevel());
        return entity;
    }

    public SymptomResponse toDto(SymptomLog entity) {
        if (entity == null) return null;
        return new SymptomResponse(
                entity.getId(),
                entity.getPatientId(),
                entity.getDescription(),
                entity.getSeverityLevel(),
                entity.getLoggedAt()
        );
    }
}
