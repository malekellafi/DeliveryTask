package org.example.deliverytask.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryTaskRequestDTO {
    private Long patientId;
    private LocalDate deliveryDate;
    private LocalTime plannedTime;

    private Long assignedStaffId; // nullable au début
    private String notes;
}
