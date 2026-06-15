package com.laston.medication_monitoring_system.reminders.repository;

import com.laston.medication_monitoring_system.reminders.entity.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, UUID> {
    List<Reminder> findByPrescriptionId(UUID prescriptionId);
    List<Reminder> findBySentFalse();
}
