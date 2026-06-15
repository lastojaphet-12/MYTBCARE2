package com.laston.medication_monitoring_system.medicationintakes.controller;

import com.laston.medication_monitoring_system.medicationintakes.dto.MedicationLogRequest;
import com.laston.medication_monitoring_system.medicationintakes.dto.MedicationLogResponse;
import com.laston.medication_monitoring_system.medicationintakes.service.MedicationLogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/logs")
public class MedicationLogController {

    private final MedicationLogService logService;

    public MedicationLogController(MedicationLogService logService) {
        this.logService = logService;
    }

    @PostMapping("/taken")
    public ResponseEntity<MedicationLogResponse> logTaken(@Valid @RequestBody MedicationLogRequest request) {
        return new ResponseEntity<>(logService.logTaken(request), HttpStatus.CREATED);
    }

    @PostMapping("/missed")
    public ResponseEntity<MedicationLogResponse> logMissed(@Valid @RequestBody MedicationLogRequest request) {
        return new ResponseEntity<>(logService.logMissed(request), HttpStatus.CREATED);
    }

    @GetMapping("/history")
    public ResponseEntity<List<MedicationLogResponse>> getHistory(@RequestParam UUID patientId) {
        return ResponseEntity.ok(logService.getPatientLogHistory(patientId));
    }
}
