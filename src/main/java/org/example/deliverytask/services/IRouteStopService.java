package org.example.deliverytask.services;

import org.example.deliverytask.dto.RouteStopRequestDTO;
import org.example.deliverytask.dto.RouteStopResponseDTO;

import java.util.List;

public interface IRouteStopService {
    RouteStopResponseDTO addStop(Long routeId, RouteStopRequestDTO dto);
    List<RouteStopResponseDTO> getStops(Long routeId);
    void deleteStop(Long stopId);

}
