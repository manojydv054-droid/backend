package com.example.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name="timetable")
public class TimetableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className;
    private String subjectName;
    private String teacherName;
    private String roomName;
    private String day;
    private String timeSlot;

    public Long getId() { return id; }

    public String getClassName() { return className; }

    public void setClassName(String className) { this.className = className; }

    public String getSubjectName() { return subjectName; }

    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public String getTeacherName() { return teacherName; }

    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }

    public String getRoomName() { return roomName; }

    public void setRoomName(String roomName) { this.roomName = roomName; }

    public String getDay() { return day; }

    public void setDay(String day) { this.day = day; }

    public String getTimeSlot() { return timeSlot; }

    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
}