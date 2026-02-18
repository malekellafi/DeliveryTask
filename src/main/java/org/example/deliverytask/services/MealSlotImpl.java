package org.example.deliverytask.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.MealSlotRequestDTO;
import org.example.deliverytask.dto.MealSlotResponseDTO;
import org.example.deliverytask.entities.MealSlot;
import org.example.deliverytask.entities.MealType;
import org.example.deliverytask.repository.MealSlotRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class MealSlotImpl implements IMealSlotService {
    private final MealSlotRepo mealSlotRepo;

    @Override
    public MealSlotResponseDTO create(MealSlotRequestDTO dto) {
        validate(dto);

        if (mealSlotRepo.existsByMealTypeAndTime(dto.getMealType(), dto.getTime())) {
            throw new IllegalStateException("MealSlot existe déjà pour ce type + time.");
        }

        MealSlot m = new MealSlot();
        m.setTime(dto.getTime());
        m.setMealType(dto.getMealType());

        return toDTO(mealSlotRepo.save(m));
    }

    @Override
    public MealSlotResponseDTO update(Long id, MealSlotRequestDTO dto) {
        validate(dto);

        MealSlot m = mealSlotRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("MealSlot introuvable: " + id));

        // (option) éviter doublon si tu changes time/type
        if (mealSlotRepo.existsByMealTypeAndTime(dto.getMealType(), dto.getTime())
                && !(m.getMealType() == dto.getMealType() && m.getTime().equals(dto.getTime()))) {
            throw new IllegalStateException("Un autre MealSlot a déjà ce type + time.");
        }

        m.setTime(dto.getTime());
        m.setMealType(dto.getMealType());

        return toDTO(m);
    }

    @Override
    public MealSlotResponseDTO getById(Long id) {
        MealSlot m = mealSlotRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("MealSlot introuvable: " + id));
        return toDTO(m);
    }

    @Override
    public List<MealSlotResponseDTO> getAll() {
        return mealSlotRepo.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<MealSlotResponseDTO> getByMealType(MealType mealType) {
        return mealSlotRepo.findByMealType(mealType).stream().map(this::toDTO).toList();
    }

    @Override
    public void delete(Long id) {
        if (!mealSlotRepo.existsById(id)) {
            throw new EntityNotFoundException("MealSlot introuvable: " + id);
        }
        mealSlotRepo.deleteById(id);
    }

    private void validate(MealSlotRequestDTO dto) {
        if (dto.getMealType() == null) throw new IllegalArgumentException("mealType obligatoire.");
        if (dto.getTime() == null) throw new IllegalArgumentException("time obligatoire.");
    }

    private MealSlotResponseDTO toDTO(MealSlot m) {
        return MealSlotResponseDTO.builder()
                .id(m.getId())
                .time(m.getTime())
                .mealType(m.getMealType())
                .build();
    }
}
