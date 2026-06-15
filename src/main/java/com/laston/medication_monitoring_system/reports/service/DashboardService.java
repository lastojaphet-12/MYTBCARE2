package com.laston.medication_monitoring_system.reports.service;

import com.laston.medication_monitoring_system.reports.dto.PatientDashboardResponse;
import com.laston.medication_monitoring_system.reports.dto.ProviderDashboardResponse;
import java.util.UUID;

public interface DashboardService {
    PatientDashboardResponse getPatientDashboardMetrics(UUID patientId);
    ProviderDashboardResponse getProviderDashboardMetrics(UUID providerId);
}
