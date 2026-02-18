package org.example.deliverytask.services;

import org.example.deliverytask.dto.AssignmentRequestDTO;
import org.example.deliverytask.dto.AssignmentResponseDTO;

import java.util.List;

public interface IAssignmentService {
    AssignmentResponseDTO create(AssignmentRequestDTO dto);

    AssignmentResponseDTO update(Long id, AssignmentRequestDTO dto);

    AssignmentResponseDTO getById(Long id);

    List<AssignmentResponseDTO> getAll();

    List<AssignmentResponseDTO> getByStaff(Long staffId, boolean activeOnly);

    List<AssignmentResponseDTO> getByPatient(Long patientId, boolean activeOnly);

    AssignmentResponseDTO deactivate(Long id); // soft delete

    void delete(Long id);
}
