package org.example.deliverytask.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RouteStopResponseDTO {
    private Long id;
    private Long routeId;
    private Long patientId;
    private Integer stopOrder;
    private String status;
    private LocalDateTime deliveredAt;
    private String notes;
}
