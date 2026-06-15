package com.laston.medication_monitoring_system.schedules.controller;

import com.laston.medication_monitoring_system.schedules.dto.ScheduleRequest;
import com.laston.medication_monitoring_system.schedules.entity.MedicationSchedule;
import com.laston.medication_monitoring_system.schedules.service.MedicationScheduleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/schedules")
public class MedicationScheduleController {

    private final MedicationScheduleService scheduleService;

    public MedicationScheduleController(MedicationScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ResponseEntity<MedicationSchedule> createSchedule(@Valid @RequestBody ScheduleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(scheduleService.createSchedule(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicationSchedule> getScheduleById(@PathVariable UUID id) {
        return ResponseEntity.ok(scheduleService.getScheduleById(id));
    }

    @GetMapping
    public ResponseEntity<List<MedicationSchedule>> getAllSchedules() {
        return ResponseEntity.ok(scheduleService.getAllSchedules());
    }

    @GetMapping("/medication/{medicationId}")
    public ResponseEntity<List<MedicationSchedule>> getSchedulesByMedicationId(@PathVariable UUID medicationId) {
        return ResponseEntity.ok(scheduleService.getSchedulesByMedicationId(medicationId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicationSchedule> updateSchedule(@PathVariable UUID id, @Valid @RequestBody ScheduleRequest request) {
        return ResponseEntity.ok(scheduleService.updateSchedule(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSchedule(@PathVariable UUID id) {
        scheduleService.deleteSchedule(id);
        return ResponseEntity.ok("Medication schedule record dropped successfully.");
    }
}
