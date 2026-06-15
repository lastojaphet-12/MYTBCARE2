package com.laston.medication_monitoring_system.alerts.service;

import com.laston.medication_monitoring_system.alerts.dto.AlertResponse;
import java.util.List;
import java.util.UUID;

public interface AlertService {
    List<AlertResponse> getAllAlerts(String status);
    AlertResponse acknowledgeAlert(UUID id);
    AlertResponse resolveAlert(UUID id);
}
