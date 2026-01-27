package com.attendance.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data // Lombok automatically creates Getters, Setters, and toString
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "target_attendance")
    private Double targetAttendance; // e.g., 75.0

    // One subject has many daily logs
//    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL)
    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore // Prevents infinite loop when converting to JSON
    private List<AttendanceLog> logs;

    @Column(name = "user_email")
    private String userEmail;

}