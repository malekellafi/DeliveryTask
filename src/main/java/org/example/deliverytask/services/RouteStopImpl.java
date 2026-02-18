package org.example.deliverytask.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.deliverytask.dto.RouteStopRequestDTO;
import org.example.deliverytask.dto.RouteStopResponseDTO;
import org.example.deliverytask.entities.*;
import org.example.deliverytask.repository.RouteRepo;
import org.example.deliverytask.repository.RouteStopRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class RouteStopImpl implements IRouteStopService{
    private final RouteRepo routeRepo;
    private final RouteStopRepo routeStopRepo;

    @Override
    public RouteStopResponseDTO addStop(Long routeId, RouteStopRequestDTO dto) {
        validate(dto);

        Route route = routeRepo.findById(routeId)
                .orElseThrow(() -> new EntityNotFoundException("Route introuvable: " + routeId));

        RouteStop s = new RouteStop();
        s.setRoute(route);
        s.setPatientId(dto.getPatientId());
        s.setStopOrder(dto.getStopOrder());
        s.setNotes(dto.getNotes());
        s.setStatus(StopStatus.PENDING);
        s.setDeliveredAt(null);

        return toDTO(routeStopRepo.save(s));
    }

    @Override
    public List<RouteStopResponseDTO> getStops(Long routeId) {
        return routeStopRepo.findByRouteIdOrderByStopOrderAsc(routeId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // ✅ Marquer livré
    public RouteStopResponseDTO markDelivered(Long stopId) {
        RouteStop s = routeStopRepo.findById(stopId)
                .orElseThrow(() -> new EntityNotFoundException("Stop introuvable: " + stopId));

        s.setStatus(StopStatus.DELIVERED);
        s.setDeliveredAt(LocalDateTime.now());

        return toDTO(s);
    }

    // ✅ Marquer raté
    public RouteStopResponseDTO markMissed(Long stopId) {
        RouteStop s = routeStopRepo.findById(stopId)
                .orElseThrow(() -> new EntityNotFoundException("Stop introuvable: " + stopId));

        s.setStatus(StopStatus.CANCELLED);
        s.setDeliveredAt(null);

        return toDTO(s);
    }

    @Override
    public void deleteStop(Long stopId) {
        if (!routeStopRepo.existsById(stopId)) {
            throw new EntityNotFoundException("Stop introuvable: " + stopId);
        }
        routeStopRepo.deleteById(stopId);
    }

    private void validate(RouteStopRequestDTO dto) {
        if (dto.getPatientId() == null) throw new IllegalArgumentException("patientId obligatoire");
        if (dto.getStopOrder() == null) throw new IllegalArgumentException("stopOrder obligatoire");
    }

    private RouteStopResponseDTO toDTO(RouteStop s) {
        return RouteStopResponseDTO.builder()
                .id(s.getId())
                .routeId(s.getRoute() != null ? s.getRoute().getId() : null)
                .patientId(s.getPatientId())
                .stopOrder(s.getStopOrder())
                .status(s.getStatus() != null ? s.getStatus().name() : null)
                .deliveredAt(s.getDeliveredAt())
                .notes(s.getNotes())
                .build();
    }
}

