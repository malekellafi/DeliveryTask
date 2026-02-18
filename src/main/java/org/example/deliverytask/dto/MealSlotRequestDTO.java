package org.example.deliverytask.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.deliverytask.entities.MealType;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MealSlotRequestDTO {
    private LocalTime time;
    private MealType mealType;
}
