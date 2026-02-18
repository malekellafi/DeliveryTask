package org.example.deliverytask.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.ShiftRequestDTO;
import org.example.deliverytask.dto.ShiftResponseDTO;
import org.example.deliverytask.entities.Shift;
import org.example.deliverytask.entities.StaffProfile;
import org.example.deliverytask.repository.ShiftRepo;
import org.example.deliverytask.repository.StaffProfileRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class ShiftImpl implements IShiftService {
    private final ShiftRepo shiftRepo;
    private final StaffProfileRepository staffRepo;

    @Override
    public ShiftResponseDTO create(ShiftRequestDTO dto) {
        validate(dto);

        StaffProfile staff = staffRepo.findById(dto.getStaffId())
                .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + dto.getStaffId()));

        Shift s = new Shift();
        s.setStaff(staff);
        s.setDayOfWeek(dto.getDayOfWeek());
        s.setStartTime(dto.getStartTime());
        s.setEndTime(dto.getEndTime());
        s.setActive(dto.getActive() != null ? dto.getActive() : true);

        return toDTO(shiftRepo.save(s));
    }

    @Override
    public ShiftResponseDTO update(Long id, ShiftRequestDTO dto) {
        validate(dto);

        Shift s = shiftRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shift introuvable: " + id));

        StaffProfile staff = staffRepo.findById(dto.getStaffId())
                .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + dto.getStaffId()));

        s.setStaff(staff);
        s.setDayOfWeek(dto.getDayOfWeek());
        s.setStartTime(dto.getStartTime());
        s.setEndTime(dto.getEndTime());
        if (dto.getActive() != null) s.setActive(dto.getActive());

        return toDTO(s);
    }

    @Override
    public ShiftResponseDTO getById(Long id) {
        Shift s = shiftRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shift introuvable: " + id));
        return toDTO(s);
    }

    @Override
    public List<ShiftResponseDTO> getAll() {
        return shiftRepo.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<ShiftResponseDTO> getByStaff(Long staffId, boolean activeOnly) {
        List<Shift> list = activeOnly
                ? shiftRepo.findByStaffIdAndActiveTrue(staffId)
                : shiftRepo.findByStaffId(staffId);
        return list.stream().map(this::toDTO).toList();
    }

    @Override
    public List<ShiftResponseDTO> getByDay(DayOfWeek day) {
        return shiftRepo.findByDayOfWeek(day).stream().map(this::toDTO).toList();
    }

    @Override
    public ShiftResponseDTO deactivate(Long id) {
        Shift s = shiftRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shift introuvable: " + id));
        s.setActive(false);
        return toDTO(s);
    }

    @Override
    public void delete(Long id) {
        if (!shiftRepo.existsById(id)) {
            throw new EntityNotFoundException("Shift introuvable: " + id);
        }
        shiftRepo.deleteById(id);
    }

    private void validate(ShiftRequestDTO dto) {
        if (dto.getStaffId() == null) throw new IllegalArgumentException("staffId obligatoire.");
        if (dto.getDayOfWeek() == null) throw new IllegalArgumentException("dayOfWeek obligatoire.");
        if (dto.getStartTime() == null) throw new IllegalArgumentException("startTime obligatoire.");
        if (dto.getEndTime() == null) throw new IllegalArgumentException("endTime obligatoire.");
    }

    private ShiftResponseDTO toDTO(Shift s) {
        return ShiftResponseDTO.builder()
                .id(s.getId())
                .staffId(s.getStaff() != null ? s.getStaff().getId() : null)
                .dayOfWeek(s.getDayOfWeek())
                .startTime(s.getStartTime())
                .endTime(s.getEndTime())
                .active(s.getActive())
                .build();
    }

}
