package org.example.deliverytask.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.DeliveryTaskRequestDTO;
import org.example.deliverytask.dto.DeliveryTaskResponseDTO;
import org.example.deliverytask.entities.DeliveryStatus;
import org.example.deliverytask.entities.DeliveryTask;
import org.example.deliverytask.repository.DeliveryTaskRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class DeliveryTaskImpl implements IDeliveryTaskService {
    private final DeliveryTaskRepo deliveryTaskRepo;

    @Override
    public DeliveryTaskResponseDTO create(DeliveryTaskRequestDTO dto) {
        validate(dto);

        DeliveryTask t = new DeliveryTask();
        t.setPatientId(dto.getPatientId());
        t.setDeliveryDate(dto.getDeliveryDate());
        t.setPlannedTime(dto.getPlannedTime());
        t.setAssignedStaffId(dto.getAssignedStaffId());
        t.setNotes(dto.getNotes());

        // status par défaut
        t.setStatus(DeliveryStatus.PLANNED);

        return toDTO(deliveryTaskRepo.save(t));
    }

    @Override
    public DeliveryTaskResponseDTO update(Long id, DeliveryTaskRequestDTO dto) {
        validate(dto);

        DeliveryTask t = deliveryTaskRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("DeliveryTask introuvable: " + id));

        t.setPatientId(dto.getPatientId());
        t.setDeliveryDate(dto.getDeliveryDate());
        t.setPlannedTime(dto.getPlannedTime());
        t.setAssignedStaffId(dto.getAssignedStaffId());
        t.setNotes(dto.getNotes());

        return toDTO(t);
    }

    @Override
    public DeliveryTaskResponseDTO getById(Long id) {
        DeliveryTask t = deliveryTaskRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("DeliveryTask introuvable: " + id));
        return toDTO(t);
    }

    @Override
    public List<DeliveryTaskResponseDTO> getAll() {
        return deliveryTaskRepo.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<DeliveryTaskResponseDTO> getByDate(LocalDate date) {
        return deliveryTaskRepo.findByDeliveryDate(date).stream().map(this::toDTO).toList();
    }

    @Override
    public List<DeliveryTaskResponseDTO> getByPatient(Long patientId) {
        return deliveryTaskRepo.findByPatientId(patientId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<DeliveryTaskResponseDTO> getByStaff(Long staffId) {
        return deliveryTaskRepo.findByAssignedStaffId(staffId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<DeliveryTaskResponseDTO> getByDateAndStatus(LocalDate date, DeliveryStatus status) {
        return deliveryTaskRepo.findByDeliveryDateAndStatus(date, status).stream().map(this::toDTO).toList();
    }

    @Override
    public DeliveryTaskResponseDTO confirm(Long id) {
        DeliveryTask t = deliveryTaskRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("DeliveryTask introuvable: " + id));

        t.setStatus(DeliveryStatus.CONFIRMED);
        t.setConfirmedAt(LocalDateTime.now());

        return toDTO(t);
    }

    @Override
    public DeliveryTaskResponseDTO markDelivered(Long id) {
        DeliveryTask t = deliveryTaskRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("DeliveryTask introuvable: " + id));

        t.setStatus(DeliveryStatus.DELIVERED);
        t.setDeliveredAt(LocalDateTime.now());

        return toDTO(t);
    }

    @Override
    public void delete(Long id) {
        if (!deliveryTaskRepo.existsById(id)) {
            throw new EntityNotFoundException("DeliveryTask introuvable: " + id);
        }
        deliveryTaskRepo.deleteById(id);
    }

    private void validate(DeliveryTaskRequestDTO dto) {
        if (dto.getPatientId() == null) throw new IllegalArgumentException("patientId obligatoire.");
        if (dto.getDeliveryDate() == null) throw new IllegalArgumentException("deliveryDate obligatoire.");
        if (dto.getPlannedTime() == null) throw new IllegalArgumentException("plannedTime obligatoire.");
    }

    private DeliveryTaskResponseDTO toDTO(DeliveryTask t) {
        return DeliveryTaskResponseDTO.builder()
                .id(t.getId())
                .patientId(t.getPatientId())
                .deliveryDate(t.getDeliveryDate())
                .plannedTime(t.getPlannedTime())
                .status(t.getStatus() != null ? t.getStatus().name() : null)
                .assignedStaffId(t.getAssignedStaffId())
                .confirmedAt(t.getConfirmedAt())
                .deliveredAt(t.getDeliveredAt())
                .notes(t.getNotes())
                .build();
    }

}
