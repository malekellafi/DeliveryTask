package org.example.deliverytask.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.RouteRequestDTO;
import org.example.deliverytask.dto.RouteResponseDTO;
import org.example.deliverytask.entities.MealSlot;
import org.example.deliverytask.entities.Route;
import org.example.deliverytask.entities.RouteStatus;
import org.example.deliverytask.entities.StaffProfile;
import org.example.deliverytask.repository.MealSlotRepo;
import org.example.deliverytask.repository.RouteRepo;
import org.example.deliverytask.repository.StaffProfileRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class RouteImpl implements IRouteService {
    private final RouteRepo routeRepo;
    private final MealSlotRepo mealSlotRepo;
    private final StaffProfileRepository staffRepo;

    @Override
    public RouteResponseDTO create(RouteRequestDTO dto) {
        validateCreate(dto);

        MealSlot slot = mealSlotRepo.findById(dto.getMealSlotId())
                .orElseThrow(() -> new EntityNotFoundException("MealSlot introuvable: " + dto.getMealSlotId()));

        StaffProfile staff = staffRepo.findById(dto.getStaffId())
                .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + dto.getStaffId()));

        Route r = new Route();
        r.setRouteDate(dto.getRouteDate());
        r.setMealSlot(slot);
        r.setStaff(staff);
        r.setLabel(dto.getLabel());
        r.setStatus(RouteStatus.PLANNED);
        r.setActive(true);

        return toDTO(routeRepo.save(r));
    }

    @Override
    public RouteResponseDTO update(Long id, RouteRequestDTO dto) {
        Route r = routeRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Route introuvable: " + id));

        if (dto.getRouteDate() != null) r.setRouteDate(dto.getRouteDate());
        if (dto.getLabel() != null) r.setLabel(dto.getLabel());

        if (dto.getMealSlotId() != null) {
            MealSlot slot = mealSlotRepo.findById(dto.getMealSlotId())
                    .orElseThrow(() -> new EntityNotFoundException("MealSlot introuvable: " + dto.getMealSlotId()));
            r.setMealSlot(slot);
        }

        if (dto.getStaffId() != null) {
            StaffProfile staff = staffRepo.findById(dto.getStaffId())
                    .orElseThrow(() -> new EntityNotFoundException("Staff introuvable: " + dto.getStaffId()));
            r.setStaff(staff);
        }

        return toDTO(r);
    }

    @Override
    public RouteResponseDTO getById(Long id) {
        Route r = routeRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Route introuvable: " + id));
        return toDTO(r);
    }

    @Override
    public List<RouteResponseDTO> getAll() {
        return routeRepo.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<RouteResponseDTO> getByDate(LocalDate date) {
        return routeRepo.findByRouteDate(date).stream().map(this::toDTO).toList();
    }

    @Override
    public List<RouteResponseDTO> getByStaff(Long staffId) {
        return routeRepo.findByStaffId(staffId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<RouteResponseDTO> getByDateAndStatus(LocalDate date, RouteStatus status) {
        return routeRepo.findByRouteDateAndStatus(date, status).stream().map(this::toDTO).toList();
    }

    @Override
    public RouteResponseDTO changeStatus(Long id, RouteStatus status) {
        Route r = routeRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Route introuvable: " + id));

        r.setStatus(status);
        return toDTO(r);
    }

    @Override
    public void delete(Long id) {
        if (!routeRepo.existsById(id)) {
            throw new EntityNotFoundException("Route introuvable: " + id);
        }
        routeRepo.deleteById(id);
    }

    private void validateCreate(RouteRequestDTO dto) {
        if (dto.getRouteDate() == null) throw new IllegalArgumentException("routeDate obligatoire");
        if (dto.getMealSlotId() == null) throw new IllegalArgumentException("mealSlotId obligatoire");
        if (dto.getStaffId() == null) throw new IllegalArgumentException("staffId obligatoire");
    }

    private RouteResponseDTO toDTO(Route r) {
        return RouteResponseDTO.builder()
                .id(r.getId())
                .routeDate(r.getRouteDate())
                .mealSlotId(r.getMealSlot() != null ? r.getMealSlot().getId() : null)
                .staffId(r.getStaff() != null ? r.getStaff().getId() : null)
                .status(r.getStatus() != null ? r.getStatus().name() : null)
                .active(r.getActive())
                .label(r.getLabel())
                .build();
    }

}
