package com.attendance.backend.repository;

import com.attendance.backend.entity.AttendanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttendanceLogRepository extends JpaRepository<AttendanceLog, Long> {
    // Magic Spring Data method: Finds the log with the highest ID (Latest) for a specific Subject
    AttendanceLog findTopBySubjectIdOrderByIdDesc(Long subjectId);
}