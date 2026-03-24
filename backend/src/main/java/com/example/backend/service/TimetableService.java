package com.example.backend.service;

import com.example.backend.entity.TimetableEntity;
import com.example.backend.entity.Teacher;
import com.example.backend.entity.Subject;
import com.example.backend.entity.Room;
import com.example.backend.entity.ClassEntity;

import com.example.backend.repository.TimetableRepository;
import com.example.backend.repository.TeacherRepository;
import com.example.backend.repository.SubjectRepository;
import com.example.backend.repository.RoomRepository;
import com.example.backend.repository.ClassRepository;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TimetableService {

    private final TimetableRepository timetableRepository;
    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;
    private final RoomRepository roomRepository;
    private final ClassRepository classRepository;

    public TimetableService(
            TimetableRepository timetableRepository,
            TeacherRepository teacherRepository,
            SubjectRepository subjectRepository,
            RoomRepository roomRepository,
            ClassRepository classRepository) {

        this.timetableRepository = timetableRepository;
        this.teacherRepository = teacherRepository;
        this.subjectRepository = subjectRepository;
        this.roomRepository = roomRepository;
        this.classRepository = classRepository;
    }

    public void generateSampleTimetable() {

        // 🔥 1. OLD DATA DELETE (IMPORTANT)
        timetableRepository.deleteAll();

        String[] days = {
                "Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"
        };

        String[] timeSlots = {
                "9-10","10-11","11-12","12-1","2-3","3-4"
        };

        List<Teacher> teachers = teacherRepository.findAll();
        List<Subject> subjects = subjectRepository.findAll();
        List<Room> rooms = roomRepository.findAll();
        List<ClassEntity> classes = classRepository.findAll();

        if (teachers.isEmpty() || subjects.isEmpty() || rooms.isEmpty() || classes.isEmpty()) {
            throw new RuntimeException("Add teachers, subjects, rooms and classes first");
        }

        Random random = new Random();

        // 🔥 2. CLASH CONTROL
        Set<String> teacherBusy = new HashSet<>();
        Set<String> roomBusy = new HashSet<>();

        for (String day : days) {

            for (String slot : timeSlots) {

                boolean assigned = false;
                int attempts = 0;

                // 🔥 Try multiple times to avoid clash
                while (!assigned && attempts < 10) {

                    Teacher teacher = teachers.get(random.nextInt(teachers.size()));
                    Subject subject = subjects.get(random.nextInt(subjects.size()));
                    Room room = rooms.get(random.nextInt(rooms.size()));
                    ClassEntity cls = classes.get(random.nextInt(classes.size()));

                    String teacherKey = teacher.getName() + "_" + day + "_" + slot;
                    String roomKey = room.getRoomName() + "_" + day + "_" + slot;

                    // ❌ Clash check
                    if (teacherBusy.contains(teacherKey) || roomBusy.contains(roomKey)) {
                        attempts++;
                        continue;
                    }

                    // ✅ Assign timetable
                    TimetableEntity timetable = new TimetableEntity();

                    timetable.setClassName(cls.getClassName());
                    timetable.setSubjectName(subject.getSubjectName());
                    timetable.setTeacherName(teacher.getName());
                    timetable.setRoomName(room.getRoomName());
                    timetable.setDay(day);
                    timetable.setTimeSlot(slot);

                    timetableRepository.save(timetable);

                    // 🔥 mark busy
                    teacherBusy.add(teacherKey);
                    roomBusy.add(roomKey);

                    assigned = true;
                }

                // ❗ fallback (agar clash avoid nahi hua)
                if (!assigned) {

                    Teacher teacher = teachers.get(0);
                    Subject subject = subjects.get(0);
                    Room room = rooms.get(0);
                    ClassEntity cls = classes.get(0);

                    TimetableEntity timetable = new TimetableEntity();

                    timetable.setClassName(cls.getClassName());
                    timetable.setSubjectName(subject.getSubjectName());
                    timetable.setTeacherName(teacher.getName());
                    timetable.setRoomName(room.getRoomName());
                    timetable.setDay(day);
                    timetable.setTimeSlot(slot);

                    timetableRepository.save(timetable);
                }
            }
        }
    }

    // 🔥 GET ALL TIMETABLE
    public List<TimetableEntity> getAll() {
        return timetableRepository.findAll();
    }
}