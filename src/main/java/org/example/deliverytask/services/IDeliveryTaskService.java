package org.example.deliverytask.services;

import org.example.deliverytask.dto.DeliveryTaskRequestDTO;
import org.example.deliverytask.dto.DeliveryTaskResponseDTO;
import org.example.deliverytask.entities.DeliveryStatus;

import java.time.LocalDate;
import java.util.List;

public interface IDeliveryTaskService {
    DeliveryTaskResponseDTO create(DeliveryTaskRequestDTO dto);

    DeliveryTaskResponseDTO update(Long id, DeliveryTaskRequestDTO dto);

    DeliveryTaskResponseDTO getById(Long id);

    List<DeliveryTaskResponseDTO> getAll();

    List<DeliveryTaskResponseDTO> getByDate(LocalDate date);

    List<DeliveryTaskResponseDTO> getByPatient(Long patientId);

    List<DeliveryTaskResponseDTO> getByStaff(Long staffId);

    List<DeliveryTaskResponseDTO> getByDateAndStatus(LocalDate date, DeliveryStatus status);

    DeliveryTaskResponseDTO confirm(Long id);

    DeliveryTaskResponseDTO markDelivered(Long id);

    void delete(Long id);
}
