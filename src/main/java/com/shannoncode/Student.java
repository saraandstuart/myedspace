package com.shannoncode;

import java.util.Objects;

public class Student {
    private final StudentId id;
    private final String name;

    public Student(StudentId id, String name) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
    }

    public StudentId id() {
        return id;
    }

    public String name() {
        return name;
    }
}
