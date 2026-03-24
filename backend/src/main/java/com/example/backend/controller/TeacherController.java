package com.example.backend.controller;

import com.example.backend.entity.Teacher;
import com.example.backend.repository.TeacherRepository;
import com.example.backend.service.TimetableService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/teacher")
public class TeacherController {

    private final TeacherRepository teacherRepository;
    private final TimetableService timetableService;

    public TeacherController(TeacherRepository teacherRepository, TimetableService timetableService) {
        this.teacherRepository = teacherRepository;
        this.timetableService = timetableService;
    }

    @PostMapping
    public Teacher addTeacher(@RequestBody Teacher teacher) {

        Teacher saved = teacherRepository.save(teacher);

        // 🔥 AUTO GENERATE TIMETABLE
        timetableService.generateSampleTimetable();

        return saved;
    }

    @GetMapping
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }
}