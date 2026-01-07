package com.attendance.backend.dto;

import lombok.Data;

@Data
public class SubjectStatsDTO {
    private Long id;
    private String name;
    private int totalClasses;
    private int attendedClasses;
    private double currentPercentage;
    private String statusMessage; // e.g., "Safe to bunk 2 classes"
}