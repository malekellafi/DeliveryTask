package org.example.deliverytask.services;

import org.example.deliverytask.dto.MealSlotRequestDTO;
import org.example.deliverytask.dto.MealSlotResponseDTO;
import org.example.deliverytask.entities.MealType;

import java.util.List;

public interface IMealSlotService {
    MealSlotResponseDTO create(MealSlotRequestDTO dto);

    MealSlotResponseDTO update(Long id, MealSlotRequestDTO dto);

    MealSlotResponseDTO getById(Long id);

    List<MealSlotResponseDTO> getAll();

    List<MealSlotResponseDTO> getByMealType(MealType mealType);

    void delete(Long id);
}
