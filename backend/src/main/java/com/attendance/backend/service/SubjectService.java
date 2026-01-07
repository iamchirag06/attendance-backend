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

    // 1. Get all subjects with calculated stats
    public List<SubjectStatsDTO> getAllSubjectsStats() {
        List<Subject> subjects = subjectRepository.findAll();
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

    // 2. Logic to calculate "Safe to Bunk" or "Must Attend"
    private String calculateStatusMessage(int total, int attended, double target) {
        if (total == 0) return "No classes yet.";

        double currentPct = ((double) attended / total) * 100;
        double targetDecimal = target / 100.0;

        if (currentPct >= target) {
            // Formula: How many more classes can I miss and still stay above target?
            // (attended) / (total + x) >= target
            int safeBunks = (int) Math.floor((attended / targetDecimal) - total);
            return "On Track! You can safely bunk " + safeBunks + " classes.";
        } else {
            // Formula: How many classes must I attend consecutively to reach target?
            // (attended + x) / (total + x) >= target
            int required = (int) Math.ceil(((targetDecimal * total) - attended) / (1.0 - targetDecimal));
            return "Warning! You must attend the next " + required + " classes.";
        }
    }

    // 3. Add a new Subject
    public Subject addSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    // 4. Mark Attendance
    public AttendanceLog markAttendance(Long subjectId, String status) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        AttendanceLog log = new AttendanceLog();
        log.setSubject(subject);
        log.setDate(LocalDate.now());
        log.setStatus(status); // "PRESENT" or "ABSENT"

        return logRepository.save(log);
    }

    // Logic to delete a subject
    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }

    // Logic to remove the LAST attendance log (Undo)
    @Transactional
    public void undoLastAttendance(Long subjectId) {
        // 1. Get the Subject
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        // 2. Get the list of logs
        List<AttendanceLog> logs = subject.getLogs();

        if (logs != null && !logs.isEmpty()) {
            // 3. Find the last log safely
            AttendanceLog lastLog = logs.stream()
                    .max(Comparator.comparing(AttendanceLog::getId))
                    .orElseThrow();

            // 4. CRITICAL STEP: Remove it from the Subject's memory list
            logs.remove(lastLog);

            // 5. Delete it from the database
            logRepository.delete(lastLog);

            // 6. Force save the subject to update the list state
            subjectRepository.save(subject);
        }
    }

    // History Record
    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
    }
}