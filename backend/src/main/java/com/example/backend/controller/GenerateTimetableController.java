package com.example.backend.controller;

import com.example.backend.service.TimetableService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/generate-timetable")
@CrossOrigin("*")
public class GenerateTimetableController {

    private final TimetableService timetableService;

    public GenerateTimetableController(TimetableService timetableService) {
        this.timetableService = timetableService;
    }

    @PostMapping
    public Map<String, String> generateTimetable() {
        try {
            timetableService.generateSampleTimetable();
            return Map.of("status", "success", "message", "Timetable Generated Successfully");
        } catch (Exception e) {
            return Map.of("status", "error", "message", e.getMessage());
        }
    }
}