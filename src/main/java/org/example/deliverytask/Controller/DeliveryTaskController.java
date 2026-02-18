package org.example.deliverytask.Controller;

import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.DeliveryTaskRequestDTO;
import org.example.deliverytask.dto.DeliveryTaskResponseDTO;
import org.example.deliverytask.entities.DeliveryStatus;
import org.example.deliverytask.services.IDeliveryTaskService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/delivery-tasks")
@AllArgsConstructor
public class DeliveryTaskController {
    private final IDeliveryTaskService deliveryTaskService;

    @PostMapping
    public DeliveryTaskResponseDTO create(@RequestBody DeliveryTaskRequestDTO dto) {
        return deliveryTaskService.create(dto);
    }

    @PutMapping("/{id}")
    public DeliveryTaskResponseDTO update(@PathVariable Long id, @RequestBody DeliveryTaskRequestDTO dto) {
        return deliveryTaskService.update(id, dto);
    }

    @GetMapping("/{id}")
    public DeliveryTaskResponseDTO getById(@PathVariable Long id) {
        return deliveryTaskService.getById(id);
    }

    @GetMapping
    public List<DeliveryTaskResponseDTO> getAll() {
        return deliveryTaskService.getAll();
    }

    @GetMapping("/date")
    public List<DeliveryTaskResponseDTO> getByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return deliveryTaskService.getByDate(date);
    }

    @GetMapping("/patient/{patientId}")
    public List<DeliveryTaskResponseDTO> getByPatient(@PathVariable Long patientId) {
        return deliveryTaskService.getByPatient(patientId);
    }

    @GetMapping("/staff/{staffId}")
    public List<DeliveryTaskResponseDTO> getByStaff(@PathVariable Long staffId) {
        return deliveryTaskService.getByStaff(staffId);
    }

    @GetMapping("/status")
    public List<DeliveryTaskResponseDTO> getByDateAndStatus(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam DeliveryStatus status
    ) {
        return deliveryTaskService.getByDateAndStatus(date, status);
    }

    @PutMapping("/{id}/confirm")
    public DeliveryTaskResponseDTO confirm(@PathVariable Long id) {
        return deliveryTaskService.confirm(id);
    }

    @PutMapping("/{id}/delivered")
    public DeliveryTaskResponseDTO delivered(@PathVariable Long id) {
        return deliveryTaskService.markDelivered(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        deliveryTaskService.delete(id);
    }
}
