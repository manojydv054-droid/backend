package com.example.backend.controller;

import com.example.backend.entity.Room;
import com.example.backend.repository.RoomRepository;
import com.example.backend.service.TimetableService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/room")
public class RoomController {

    private final RoomRepository roomRepository;
    private final TimetableService timetableService;

    public RoomController(RoomRepository roomRepository, TimetableService timetableService) {
        this.roomRepository = roomRepository;
        this.timetableService = timetableService;
    }

    @PostMapping
    public Room addRoom(@RequestBody Room room) {

        Room saved = roomRepository.save(room);

        // 🔥 AUTO GENERATE
        timetableService.generateSampleTimetable();

        return saved;
    }

    @GetMapping
    public List<Room> getRooms() {
        return roomRepository.findAll();
    }
}