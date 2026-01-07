package com.attendance.backend.controller;

import com.attendance.backend.dto.SubjectStatsDTO;
import com.attendance.backend.entity.AttendanceLog;
import com.attendance.backend.entity.Subject;
import com.attendance.backend.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "*") // Allows React (running on a different port) to access this
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    // 1. Get Dashboard Data (Subjects + Percentage + Status)
    @GetMapping
    public List<SubjectStatsDTO> getDashboard() {
        return subjectService.getAllSubjectsStats();
    }

    // 2. Add a new Subject (e.g., "Compiler Design")
    @PostMapping
    public Subject addSubject(@RequestBody Subject subject) {
        return subjectService.addSubject(subject);
    }

    // 3. Mark Attendance (Present/Absent)
    // Example URL: /api/subjects/1/attendance?status=PRESENT
    @PostMapping("/{id}/attendance")
    public AttendanceLog markAttendance(
            @PathVariable Long id,
            @RequestParam String status) {
        return subjectService.markAttendance(id, status);
    }

    // Inside SubjectController.java
    @DeleteMapping("/{id}/undo") // <--- This matches the URL called by React
    public void undoAttendance(@PathVariable Long id) {
        subjectService.undoLastAttendance(id);
    }

    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
    }

    @GetMapping("/{id}/logs")
    public List<AttendanceLog> getSubjectLogs(@PathVariable Long id) {
        Subject subject = subjectService.getSubjectById(id); // We'll add this helper in Service next

        // Return logs sorted by date (Newest date at the top)
        return subject.getLogs().stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .collect(Collectors.toList());
    }
}