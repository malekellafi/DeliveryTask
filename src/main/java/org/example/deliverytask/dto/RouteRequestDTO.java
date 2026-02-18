package org.example.deliverytask.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RouteRequestDTO {
    private LocalDate routeDate;
    private Long mealSlotId;
    private Long staffId;
    private String label;
}
