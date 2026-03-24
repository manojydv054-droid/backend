package com.example.backend.controller;

import com.example.backend.entity.TimetableEntity;
import com.example.backend.repository.TimetableRepository;
import com.example.backend.service.TimetableService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/timetable")
public class TimetableController {

    private final TimetableRepository timetableRepository;
    private final TimetableService timetableService;

    public TimetableController(TimetableRepository timetableRepository,
                               TimetableService timetableService) {
        this.timetableRepository = timetableRepository;
        this.timetableService = timetableService;
    }

    // 🔥 GENERATE TIMETABLE (IMPORTANT)
    @PostMapping("/generate")
    public String generateTimetable() {
        timetableService.generateSampleTimetable();
        return "Timetable Generated Successfully";
    }

    // 🔥 GET ALL TIMETABLE
    @GetMapping
    public List<TimetableEntity> getTimetable() {
        return timetableRepository.findAll();
    }

    // 🔥 OPTIONAL: CLEAR TABLE
    @DeleteMapping("/clear")
    public String clearTimetable() {
        timetableRepository.deleteAll();
        return "Timetable Cleared";
    }
}