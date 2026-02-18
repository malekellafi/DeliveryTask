package org.example.deliverytask.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class AssignmentRequestDTO {
    private Long staffId;
    private Long patientId;
    private LocalDate startDate;
    private LocalDate endDate;

}
