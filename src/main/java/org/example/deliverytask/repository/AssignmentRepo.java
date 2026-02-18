package org.example.deliverytask.repository;

import org.example.deliverytask.entities.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface AssignmentRepo extends JpaRepository<Assignment, Long> {

        List<Assignment> findByPatientId(Long patientId);
        List<Assignment> findByStaffId(Long staffId); // staff.id
        List<Assignment> findByStaffIdAndActiveTrue(Long staffId);
        List<Assignment> findByPatientIdAndActiveTrue(Long patientId);
         boolean existsByStaffIdAndPatientIdAndActiveTrue(Long staffId, Long patientId);
}
