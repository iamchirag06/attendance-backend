package com.attendance.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    // This endpoint is for UptimeRobot to keep the server awake
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}

