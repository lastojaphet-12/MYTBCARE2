package com.laston.medication_monitoring_system.reports.dto;

import java.util.UUID;

public record PatientDashboardResponse(
        UUID patientId,
        long totalPrescriptionsActive,
        long medicationsTakenToday,
        long medicationsMissedThisMonth,
        double overallAdherenceRate,
        long activeUnresolvedAlerts
) {}
