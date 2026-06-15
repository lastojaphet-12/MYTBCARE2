package com.laston.medication_monitoring_system.reports.controller;

import com.laston.medication_monitoring_system.reports.dto.PatientDashboardResponse;
import com.laston.medication_monitoring_system.reports.dto.ProviderDashboardResponse;
import com.laston.medication_monitoring_system.reports.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/patient")
    public ResponseEntity<PatientDashboardResponse> getPatientDashboard(@RequestParam UUID patientId) {
        return ResponseEntity.ok(dashboardService.getPatientDashboardMetrics(patientId));
    }

    @GetMapping("/provider")
    public ResponseEntity<ProviderDashboardResponse> getProviderDashboard(@RequestParam UUID providerId) {
        return ResponseEntity.ok(dashboardService.getProviderDashboardMetrics(providerId));
    }
}
