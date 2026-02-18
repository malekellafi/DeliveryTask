package org.example.deliverytask.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.StaffProfileRequestDTO;
import org.example.deliverytask.dto.StaffProfileResponseDTO;
import org.example.deliverytask.entities.StaffProfile;
import org.example.deliverytask.repository.StaffProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class StaffProfileImpl implements IStaffProfileService {

    private final StaffProfileRepository staffRepo;

    @Override
    public StaffProfileResponseDTO create(StaffProfileRequestDTO dto) {
        validate(dto);

        StaffProfile s = new StaffProfile();
        s.setFullName(dto.getFullName());
        s.setPhone(dto.getPhone());
        s.setActive(dto.getActive() != null ? dto.getActive() : true);

        return toDTO(staffRepo.save(s));
    }

    @Override
    public StaffProfileResponseDTO update(Long id, StaffProfileRequestDTO dto) {
        validate(dto);

        StaffProfile s = staffRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + id));

        s.setFullName(dto.getFullName());
        s.setPhone(dto.getPhone());
        if (dto.getActive() != null) s.setActive(dto.getActive());

        return toDTO(s);
    }

    @Override
    public StaffProfileResponseDTO getById(Long id) {
        StaffProfile s = staffRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + id));
        return toDTO(s);
    }

    @Override
    public List<StaffProfileResponseDTO> getAll() {
        return staffRepo.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<StaffProfileResponseDTO> getActive() {
        return staffRepo.findByActiveTrue().stream().map(this::toDTO).toList();
    }

    @Override
    public List<StaffProfileResponseDTO> searchByName(String q) {
        if (q == null || q.isBlank()) return getAll();
        return staffRepo.findByFullNameContainingIgnoreCase(q).stream().map(this::toDTO).toList();
    }

    @Override
    public StaffProfileResponseDTO deactivate(Long id) {
        StaffProfile s = staffRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + id));
        s.setActive(false);
        return toDTO(s);
    }

    @Override
    public void delete(Long id) {
        if (!staffRepo.existsById(id)) {
            throw new EntityNotFoundException("Staff introuvable: " + id);
        }
        staffRepo.deleteById(id);
    }

    private void validate(StaffProfileRequestDTO dto) {
        if (dto.getFullName() == null || dto.getFullName().isBlank())
            throw new IllegalArgumentException("fullName obligatoire.");
    }

    private StaffProfileResponseDTO toDTO(StaffProfile s) {
        return StaffProfileResponseDTO.builder()
                .id(s.getId())
                .fullName(s.getFullName())
                .phone(s.getPhone())
                .active(s.getActive())
                .build();
    }

}
