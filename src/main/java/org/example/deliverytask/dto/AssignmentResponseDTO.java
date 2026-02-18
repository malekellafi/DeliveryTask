package org.example.deliverytask.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentResponseDTO {
    private Long id;
    private Long staffId;
    private Long patientId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean active;
}
