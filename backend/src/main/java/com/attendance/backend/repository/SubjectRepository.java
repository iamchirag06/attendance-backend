package com.attendance.backend.repository;

import com.attendance.backend.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    @Query("SELECT s FROM Subject s ORDER BY s.id ASC")
    List<Subject> findAllOrderById();

    // Find only subjects belonging to the logged-in user
    List<Subject> findByUserEmail(String userEmail);

    // Find a specific subject only if it belongs to the user (Security check)
    Optional<Subject> findByIdAndUserEmail(Long id, String userEmail);
}