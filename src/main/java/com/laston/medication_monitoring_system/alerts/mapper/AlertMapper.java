package com.laston.medication_monitoring_system.alerts.mapper;

import com.laston.medication_monitoring_system.alerts.dto.AlertResponse;
import com.laston.medication_monitoring_system.alerts.entity.Alert;
import org.springframework.stereotype.Component;

@Component
public class AlertMapper {

    public AlertResponse toDto(Alert entity) {
        if (entity == null) return null;
        return new AlertResponse(
                entity.getId(),
                entity.getPatientId(),
                entity.getType(),
                entity.getMessage(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getAcknowledgedAt(),
                entity.getResolvedAt()
        );
    }
}
