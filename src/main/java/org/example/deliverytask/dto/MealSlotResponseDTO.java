package org.example.deliverytask.dto;

import lombok.*;
import org.example.deliverytask.entities.MealType;

import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MealSlotResponseDTO {
    private Long id;
    private LocalTime time;
    private MealType mealType;
}
