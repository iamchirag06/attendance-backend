package com.attendance.backend.service;

import com.attendance.backend.dto.SubjectStatsDTO;
import com.attendance.backend.entity.AttendanceLog;
import com.attendance.backend.entity.Subject;
import com.attendance.backend.repository.AttendanceLogRepository;
import com.attendance.backend.repository.SubjectRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private AttendanceLogRepository logRepository;

    // 1. Get ONLY subjects belonging to the logged-in user
    public List<SubjectStatsDTO> getAllSubjectsStats(String userEmail) {
        // Updated from findAll() to filter by userEmail
        List<Subject> subjects = subjectRepository.findByUserEmail(userEmail);
        List<SubjectStatsDTO> statsList = new ArrayList<>();

        for (Subject subject : subjects) {
            SubjectStatsDTO dto = new SubjectStatsDTO();
            dto.setId(subject.getId());
            dto.setName(subject.getName());

            List<AttendanceLog> logs = subject.getLogs();
            int total = logs.size();
            int attended = (int) logs.stream().filter(l -> "PRESENT".equals(l.getStatus())).count();

            dto.setTotalClasses(total);
            dto.setAttendedClasses(attended);

            double percentage = (total == 0) ? 0.0 : ((double) attended / total) * 100;
            dto.setCurrentPercentage(percentage);

            dto.setStatusMessage(calculateStatusMessage(total, attended, subject.getTargetAttendance()));
            statsList.add(dto);
        }
        return statsList;
    }

    private String calculateStatusMessage(int total, int attended, double target) {
        if (total == 0) return "No classes yet.";
        double currentPct = ((double) attended / total) * 100;
        double targetDecimal = target / 100.0;

        if (currentPct >= target) {
            int safeBunks = (int) Math.floor((attended / targetDecimal) - total);
            return "On Track! You can safely bunk " + safeBunks + " classes.";
        } else {
            int required = (int) Math.ceil(((targetDecimal * total) - attended) / (1.0 - targetDecimal));
            return "Warning! You must attend the next " + required + " classes.";
        }
    }

    // 2. Add a new Subject with userEmail ownership
    public Subject addSubject(Subject subject, String userEmail) {
        subject.setUserEmail(userEmail); // Force set the owner
        return subjectRepository.save(subject);
    }

    // 3. Mark Attendance (Secure check)
    public AttendanceLog markAttendance(Long subjectId, String status, String userEmail) {
        // Ensure subject exists AND belongs to this user
        Subject subject = subjectRepository.findByIdAndUserEmail(subjectId, userEmail)
                .orElseThrow(() -> new RuntimeException("Subject not found or unauthorized"));

        AttendanceLog log = new AttendanceLog();
        log.setSubject(subject);
        log.setDate(LocalDate.now());
        log.setStatus(status);
        log.setUserEmail(userEmail); // Link log to user as well for safety

        return logRepository.save(log);
    }

    // 4. Secure delete
    public void deleteSubject(Long id, String userEmail) {
        Subject subject = subjectRepository.findByIdAndUserEmail(id, userEmail)
                .orElseThrow(() -> new RuntimeException("Unauthorized delete attempt"));
        subjectRepository.delete(subject);
    }

    // 5. Secure Undo
    @Transactional
    public void undoLastAttendance(Long subjectId, String userEmail) {
        Subject subject = subjectRepository.findByIdAndUserEmail(subjectId, userEmail)
                .orElseThrow(() -> new RuntimeException("Subject not found or unauthorized"));

        List<AttendanceLog> logs = subject.getLogs();

        if (logs != null && !logs.isEmpty()) {
            AttendanceLog lastLog = logs.stream()
                    .max(Comparator.comparing(AttendanceLog::getId))
                    .orElseThrow();

            logs.remove(lastLog);
            logRepository.delete(lastLog);
            subjectRepository.save(subject);
        }
    }

    // 6. Secure History fetch
    public Subject getSubjectById(Long id, String userEmail) {
        return subjectRepository.findByIdAndUserEmail(id, userEmail)
                .orElseThrow(() -> new RuntimeException("Unauthorized access to subject history"));
    }
}