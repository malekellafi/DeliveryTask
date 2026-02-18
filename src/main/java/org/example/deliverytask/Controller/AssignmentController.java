package org.example.deliverytask.Controller;

import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.AssignmentRequestDTO;
import org.example.deliverytask.dto.AssignmentResponseDTO;
import org.example.deliverytask.services.IAssignmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@AllArgsConstructor
public class AssignmentController {

    private final IAssignmentService assignmentService;

    @PostMapping
    public AssignmentResponseDTO create(@RequestBody AssignmentRequestDTO dto) {
        return assignmentService.create(dto);
    }

    @PutMapping("/{id}")
    public AssignmentResponseDTO update(@PathVariable Long id,
                                        @RequestBody AssignmentRequestDTO dto) {
        return assignmentService.update(id, dto);
    }

    @GetMapping("/{id}")
    public AssignmentResponseDTO getById(@PathVariable Long id) {
        return assignmentService.getById(id);
    }

    @GetMapping
    public List<AssignmentResponseDTO> getAll() {
        return assignmentService.getAll();
    }

    @GetMapping("/staff/{staffId}")
    public List<AssignmentResponseDTO> getByStaff(@PathVariable Long staffId,
                                                  @RequestParam(defaultValue = "true") boolean activeOnly) {
        return assignmentService.getByStaff(staffId, activeOnly);
    }

    @GetMapping("/patient/{patientId}")
    public List<AssignmentResponseDTO> getByPatient(@PathVariable Long patientId,
                                                    @RequestParam(defaultValue = "true") boolean activeOnly) {
        return assignmentService.getByPatient(patientId, activeOnly);
    }

    @PutMapping("/{id}/deactivate")
    public AssignmentResponseDTO deactivate(@PathVariable Long id) {
        return assignmentService.deactivate(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        assignmentService.delete(id);
    }
}
