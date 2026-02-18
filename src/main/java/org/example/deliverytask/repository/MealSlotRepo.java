package org.example.deliverytask.repository;

import org.example.deliverytask.entities.MealSlot;
import org.example.deliverytask.entities.MealType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface MealSlotRepo extends JpaRepository<MealSlot, Long> {
    List<MealSlot> findByMealType(MealType mealType);

    Optional<MealSlot> findByMealTypeAndTime(MealType mealType, LocalTime time);

    boolean existsByMealTypeAndTime(MealType mealType, LocalTime time);
}

