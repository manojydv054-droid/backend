package com.example.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "class_table")
public class ClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className;

    public ClassEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getClassName() {
        return className;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}