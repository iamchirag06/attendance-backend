package com.attendance.backend.repository;

import com.attendance.backend.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    // JpaRepository gives us methods like save(), findById(), findAll() for free!
}