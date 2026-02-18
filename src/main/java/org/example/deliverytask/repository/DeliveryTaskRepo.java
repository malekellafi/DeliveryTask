package org.example.deliverytask.repository;

import org.example.deliverytask.entities.DeliveryStatus;
import org.example.deliverytask.entities.DeliveryTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DeliveryTaskRepo extends JpaRepository<DeliveryTask, Long> {
    List<DeliveryTask> findByDeliveryDate(LocalDate deliveryDate);

    List<DeliveryTask> findByPatientId(Long patientId);

    List<DeliveryTask> findByAssignedStaffId(Long assignedStaffId);

    List<DeliveryTask> findByAssignedStaffIdAndDeliveryDate(Long assignedStaffId, LocalDate deliveryDate);

    List<DeliveryTask> findByDeliveryDateAndStatus(LocalDate deliveryDate, DeliveryStatus status);
}

