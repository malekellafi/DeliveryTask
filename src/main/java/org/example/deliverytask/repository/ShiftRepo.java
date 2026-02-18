package org.example.deliverytask.repository;

import org.example.deliverytask.entities.Shift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.List;

public interface ShiftRepo extends JpaRepository<Shift, Long> {
    List<Shift> findByStaffId(Long staffId);

    List<Shift> findByStaffIdAndActiveTrue(Long staffId);

    List<Shift> findByDayOfWeek(DayOfWeek dayOfWeek);
}
