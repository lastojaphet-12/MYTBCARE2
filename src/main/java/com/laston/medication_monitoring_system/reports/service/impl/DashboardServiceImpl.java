package com.laston.medication_monitoring_system.reports.service.impl;

import com.laston.medication_monitoring_system.reports.dto.PatientDashboardResponse;
import com.laston.medication_monitoring_system.reports.dto.ProviderDashboardResponse;
import com.laston.medication_monitoring_system.reports.service.DashboardService;
import com.laston.medication_monitoring_system.prescriptions.repository.PrescriptionRepository;
import com.laston.medication_monitoring_system.medicationintakes.repository.MedicationLogRepository;
import com.laston.medication_monitoring_system.alerts.repository.AlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final PrescriptionRepository prescriptionRepository;
    private final MedicationLogRepository logRepository;
    private final AlertRepository alertRepository;

    public DashboardServiceImpl(
            PrescriptionRepository prescriptionRepository,
            MedicationLogRepository logRepository,
            AlertRepository alertRepository) {
        this.prescriptionRepository = prescriptionRepository;
        this.logRepository = logRepository;
        this.alertRepository = alertRepository;
    }

    @Override
    public PatientDashboardResponse getPatientDashboardMetrics(UUID patientId) {
        long prescriptionsCount = prescriptionRepository.findByPatientId(patientId).size();
        long logsCount = logRepository.findByPatientIdOrderByLoggedAtDesc(patientId).size();

        double mockAdherenceRate = logsCount > 0 ? 88.5 : 100.0;

        return new PatientDashboardResponse(
                patientId,
                prescriptionsCount,
                0L,
                0L,
                mockAdherenceRate,
                0L
        );
    }

    @Override
    public ProviderDashboardResponse getProviderDashboardMetrics(UUID providerId) {
        long activeAlerts = alertRepository.findByStatusOrderByCreatedAtDesc("TRIGGERED").size();

        return new ProviderDashboardResponse(
                providerId,
                0L, // Dynamic calculation detached from unresolved cross-packages
                activeAlerts,
                0L,
                92.4
        );
    }
}
