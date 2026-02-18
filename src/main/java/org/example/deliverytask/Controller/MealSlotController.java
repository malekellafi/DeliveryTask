package org.example.deliverytask.Controller;

import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.MealSlotRequestDTO;
import org.example.deliverytask.dto.MealSlotResponseDTO;
import org.example.deliverytask.entities.MealType;
import org.example.deliverytask.services.IMealSlotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meal-slots")
@AllArgsConstructor
public class MealSlotController {
    private final IMealSlotService mealSlotService;

    // ✅ CREATE
    @PostMapping

    public MealSlotResponseDTO create(@RequestBody MealSlotRequestDTO dto) {
        return mealSlotService.create(dto);
    }

    @PutMapping("/{id}")
    public MealSlotResponseDTO update(@PathVariable Long id, @RequestBody MealSlotRequestDTO dto) {
        return mealSlotService.update(id, dto);
    }

    @GetMapping("/{id}")
    public MealSlotResponseDTO getById(@PathVariable Long id) {
        return mealSlotService.getById(id);
    }


    @GetMapping
    public List<MealSlotResponseDTO> getAll() {
        return mealSlotService.getAll();
    }

    @GetMapping("/type")
    public List<MealSlotResponseDTO> getByMealType(@RequestParam MealType mealType) {
        return mealSlotService.getByMealType(mealType);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        mealSlotService.delete(id);
    }
}


