package com.example.backend.controller;

import com.example.backend.entity.Subject;
import com.example.backend.repository.SubjectRepository;
import com.example.backend.service.TimetableService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/subject")
public class SubjectController {

    private final SubjectRepository subjectRepository;
    private final TimetableService timetableService;

    public SubjectController(SubjectRepository subjectRepository, TimetableService timetableService) {
        this.subjectRepository = subjectRepository;
        this.timetableService = timetableService;
    }

    @PostMapping
    public Subject addSubject(@RequestBody Subject subject) {

        Subject saved = subjectRepository.save(subject);

        // 🔥 AUTO GENERATE TIMETABLE
        timetableService.generateSampleTimetable();

        return saved;
    }

    @GetMapping
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
}