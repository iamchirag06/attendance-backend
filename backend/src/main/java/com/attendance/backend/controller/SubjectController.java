package com.attendance.backend.controller;

import com.attendance.backend.dto.SubjectStatsDTO;
import com.attendance.backend.entity.AttendanceLog;
import com.attendance.backend.entity.Subject;
import com.attendance.backend.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "*")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    // 1. Get Dashboard Data (Filtered by User)
    @GetMapping
    public List<SubjectStatsDTO> getDashboard(@RequestHeader("X-User-Email") String email) {
        return subjectService.getAllSubjectsStats(email);
    }

    // 2. Add a new Subject linked to the user
    @PostMapping
    public Subject addSubject(@RequestBody Subject subject, @RequestHeader("X-User-Email") String email) {
        return subjectService.addSubject(subject, email);
    }

    // 3. Mark Attendance (Secure)
    @PostMapping("/{id}/attendance")
    public AttendanceLog markAttendance(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestHeader("X-User-Email") String email) {
        return subjectService.markAttendance(id, status, email);
    }

    // 4. Undo last attendance (Secure)
    @DeleteMapping("/{id}/undo")
    public void undoAttendance(@PathVariable Long id, @RequestHeader("X-User-Email") String email) {
        subjectService.undoLastAttendance(id, email);
    }

    // 5. Delete subject (Secure)
    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable Long id, @RequestHeader("X-User-Email") String email) {
        subjectService.deleteSubject(id, email);
    }

    // 6. Get subject history (Filtered and Sorted)
    @GetMapping("/{id}/logs")
    public List<AttendanceLog> getSubjectLogs(@PathVariable Long id, @RequestHeader("X-User-Email") String email) {
        // Use the secure service method that checks both ID and Email
        Subject subject = subjectService.getSubjectById(id, email);

        // Return logs sorted by ID or Date (Newest first)
        return subject.getLogs().stream()
                .sorted((a, b) -> b.getId().compareTo(a.getId()))
                .collect(Collectors.toList());
    }
}