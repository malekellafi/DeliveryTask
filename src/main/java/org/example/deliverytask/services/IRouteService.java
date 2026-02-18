package org.example.deliverytask.services;

import org.example.deliverytask.dto.RouteRequestDTO;
import org.example.deliverytask.dto.RouteResponseDTO;
import org.example.deliverytask.entities.RouteStatus;

import java.time.LocalDate;
import java.util.List;

public interface IRouteService {
    RouteResponseDTO create(RouteRequestDTO dto);
    RouteResponseDTO update(Long id, RouteRequestDTO dto);
    RouteResponseDTO getById(Long id);
    List<RouteResponseDTO> getAll();
    List<RouteResponseDTO> getByDate(LocalDate date);
    List<RouteResponseDTO> getByStaff(Long staffId);
    List<RouteResponseDTO> getByDateAndStatus(LocalDate date, RouteStatus status);
    RouteResponseDTO changeStatus(Long id, RouteStatus status);
    void delete(Long id);
}
