package com.laston.medication_monitoring_system.alerts.service.impl;

import com.laston.medication_monitoring_system.alerts.dto.AlertResponse;
import com.laston.medication_monitoring_system.alerts.entity.Alert;
import com.laston.medication_monitoring_system.alerts.mapper.AlertMapper;
import com.laston.medication_monitoring_system.alerts.repository.AlertRepository;
import com.laston.medication_monitoring_system.alerts.service.AlertService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class AlertServiceImpl implements AlertService {

    private final AlertRepository alertRepository;
    private final AlertMapper alertMapper;

    public AlertServiceImpl(AlertRepository alertRepository, AlertMapper alertMapper) {
        this.alertRepository = alertRepository;
        this.alertMapper = alertMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlertResponse> getAllAlerts(String status) {
        List<Alert> alerts = (status != null) ?
                alertRepository.findByStatusOrderByCreatedAtDesc(status.toUpperCase()) :
                alertRepository.findAllByOrderByCreatedAtDesc();

        return alerts.stream()
                .map(alertMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AlertResponse acknowledgeAlert(UUID id) {
        Alert alert = alertRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Alert not found with id: " + id));
        alert.setStatus("ACKNOWLEDGED");
        alert.setAcknowledgedAt(LocalDateTime.now());
        return alertMapper.toDto(alertRepository.save(alert));
    }

    @Override
    public AlertResponse resolveAlert(UUID id) {
        Alert alert = alertRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Alert not found with id: " + id));
        alert.setStatus("RESOLVED");
        alert.setResolvedAt(LocalDateTime.now());
        return alertMapper.toDto(alertRepository.save(alert));
    }
}
