package org.example.deliverytask.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.AssignmentRequestDTO;
import org.example.deliverytask.dto.AssignmentResponseDTO;
import org.example.deliverytask.entities.Assignment;
import org.example.deliverytask.entities.StaffProfile;
import org.example.deliverytask.repository.AssignmentRepo;
import org.example.deliverytask.repository.StaffProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional

public class AssignmentImpl implements IAssignmentService {
    private final AssignmentRepo asssignemntRepo;
    private final StaffProfileRepository staffProfileRepository;

    @Override
    public AssignmentResponseDTO create(AssignmentRequestDTO dto) {
        validate(dto);

        if (asssignemntRepo.existsByStaffIdAndPatientIdAndActiveTrue(dto.getStaffId(), dto.getPatientId())) {
            throw new IllegalStateException("Affectation active déjà existante pour ce staff et ce patient.");
        }

        StaffProfile staff = staffProfileRepository.findById(dto.getStaffId())
                .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + dto.getStaffId()));

        Assignment a = new Assignment();
        a.setStaff(staff);
        a.setPatientId(dto.getPatientId());
        a.setStartDate(dto.getStartDate());
        a.setEndDate(dto.getEndDate());
        a.setActive(true);

        return toDTO(asssignemntRepo.save(a));
    }

    @Override
    public AssignmentResponseDTO update(Long id, AssignmentRequestDTO dto) {
        validate(dto);

        Assignment a = asssignemntRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Assignment introuvable: " + id));

        StaffProfile staff = staffProfileRepository.findById(dto.getStaffId())
                .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + dto.getStaffId()));

        a.setStaff(staff);
        a.setPatientId(dto.getPatientId());
        a.setStartDate(dto.getStartDate());
        a.setEndDate(dto.getEndDate());

        return toDTO(a);
    }

    @Override

    public AssignmentResponseDTO getById(Long id) {
        Assignment a = asssignemntRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Assignment introuvable: " + id));
        return toDTO(a);
    }

    @Override

    public List<AssignmentResponseDTO> getAll() {
        return asssignemntRepo.findAll().stream().map(this::toDTO).toList();
    }

    @Override

    public List<AssignmentResponseDTO> getByStaff(Long staffId, boolean activeOnly) {
        List<Assignment> list = activeOnly
                ? asssignemntRepo.findByStaffIdAndActiveTrue(staffId)
                : asssignemntRepo.findByStaffId(staffId);
        return list.stream().map(this::toDTO).toList();
    }

    @Override

    public List<AssignmentResponseDTO> getByPatient(Long patientId, boolean activeOnly) {
        List<Assignment> list = activeOnly
                ? asssignemntRepo.findByPatientIdAndActiveTrue(patientId)
                : asssignemntRepo.findByPatientId(patientId);
        return list.stream().map(this::toDTO).toList();
    }

    @Override
    public AssignmentResponseDTO deactivate(Long id) {
        Assignment a = asssignemntRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Assignment introuvable: " + id));
        a.setActive(false);
        return toDTO(a);
    }

    @Override
    public void delete(Long id) {
        if (!asssignemntRepo.existsById(id)) {
            throw new EntityNotFoundException("Assignment introuvable: " + id);
        }
        asssignemntRepo.deleteById(id);
    }

    private void validate(AssignmentRequestDTO dto) {
        if (dto.getStaffId() == null) throw new IllegalArgumentException("staffId est obligatoire.");
        if (dto.getPatientId() == null) throw new IllegalArgumentException("patientId est obligatoire.");
        if (dto.getStartDate() == null) throw new IllegalArgumentException("startDate est obligatoire.");
    }

    private AssignmentResponseDTO toDTO(Assignment a) {
        return AssignmentResponseDTO.builder()
                .id(a.getId())
                .staffId(a.getStaff() != null ? a.getStaff().getId() : null)
                .patientId(a.getPatientId())
                .startDate(a.getStartDate())
                .endDate(a.getEndDate())
                .active(a.getActive())
                .build();
    }
}



