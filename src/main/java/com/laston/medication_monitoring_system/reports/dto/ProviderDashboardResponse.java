package com.laston.medication_monitoring_system.reports.dto;

import java.util.UUID;

public record ProviderDashboardResponse(
        UUID providerId,
        long totalAssignedPatients,
        long activeCriticalAlertsCount,
        long unreadMessagesCount,
        double averagePatientAdherenceRate
) {}
