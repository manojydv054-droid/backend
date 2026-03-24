package com.example.backend.controller;

import com.example.backend.entity.ClassEntity;
import com.example.backend.repository.ClassRepository;
import com.example.backend.service.TimetableService;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/class")
public class ClassController {

    private final ClassRepository classRepository;
    private final TimetableService timetableService;

    public ClassController(ClassRepository classRepository, TimetableService timetableService) {
        this.classRepository = classRepository;
        this.timetableService = timetableService;
    }

    @PostMapping
    public ClassEntity addClass(@RequestBody ClassEntity cls) {

        ClassEntity saved = classRepository.save(cls);

        // 🔥 AUTO GENERATE TIMETABLE
        timetableService.generateSampleTimetable();

        return saved;
    }
}