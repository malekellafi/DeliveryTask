package org.example.deliverytask.repository;

import org.example.deliverytask.entities.StaffProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StaffProfileRepository extends JpaRepository<StaffProfile, Long> {
    List<StaffProfile> findByActiveTrue();

    List<StaffProfile> findByFullNameContainingIgnoreCase(String fullName);
}
