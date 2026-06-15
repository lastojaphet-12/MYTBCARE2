package com.laston.medication_monitoring_system.reminders.controller;

import com.laston.medication_monitoring_system.reminders.dto.ReminderRequest;
import com.laston.medication_monitoring_system.reminders.dto.ReminderResponse;
import com.laston.medication_monitoring_system.reminders.service.ReminderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reminders")
public class ReminderController {

    private final ReminderService reminderService;

    public ReminderController(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @PostMapping
    public ResponseEntity<ReminderResponse> createReminder(@Valid @RequestBody ReminderRequest request) {
        return new ResponseEntity<>(reminderService.createReminder(request), HttpStatus.CREATED);
    }




    @GetMapping("/prescription/{prescriptionId}")
    public ResponseEntity<List<ReminderResponse>> getByPrescription(@PathVariable UUID prescriptionId) {
        return ResponseEntity.ok(reminderService.getRemindersByPrescription(prescriptionId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(@PathVariable UUID id, @RequestParam boolean sent) {
        reminderService.updateReminderStatus(id, sent);
        return ResponseEntity.noContent().build();
    }
}
