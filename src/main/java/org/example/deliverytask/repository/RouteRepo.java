package org.example.deliverytask.repository;

import org.example.deliverytask.entities.Route;
import org.example.deliverytask.entities.RouteStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface RouteRepo extends JpaRepository<Route, Long> {
    List<Route> findByRouteDate(LocalDate routeDate);

    List<Route> findByStaffId(Long staffId);

    List<Route> findByRouteDateAndStatus(LocalDate routeDate, RouteStatus status);

}
