package com.laston.medication_monitoring_system.alerts.controller;

import com.laston.medication_monitoring_system.alerts.dto.AlertResponse;
import com.laston.medication_monitoring_system.alerts.service.AlertService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    public ResponseEntity<List<AlertResponse>> getAlerts(@RequestParam(required = false) String status) {
        return ResponseEntity.ok(alertService.getAllAlerts(status));
    }

    @PutMapping("/{id}/acknowledge")
    public ResponseEntity<AlertResponse> acknowledgeAlert(@PathVariable UUID id) {
        return ResponseEntity.ok(alertService.acknowledgeAlert(id));
    }

    @PutMapping("/{id}/resolve")
    public ResponseEntity<AlertResponse> resolveAlert(@PathVariable UUID id) {
        return ResponseEntity.ok(alertService.resolveAlert(id));
    }
}
