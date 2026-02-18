package org.example.deliverytask.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryTaskResponseDTO {
    private Long id;

    private Long patientId;
    private LocalDate deliveryDate;
    private LocalTime plannedTime;

    private String status; // PLANNED/CONFIRMED/DELIVERED...

    private Long assignedStaffId;

    private LocalDateTime confirmedAt;
    private LocalDateTime deliveredAt;

    private String notes;
}
