package org.example.deliverytask.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RouteResponseDTO {
    private Long id;
    private LocalDate routeDate;
    private Long mealSlotId;
    private Long staffId;
    private String status;
    private Boolean active;
    private String label;
}
