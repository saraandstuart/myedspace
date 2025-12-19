package com.shannoncode;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Course {

    private final CourseId id;
    private final String name;
    private final LocalDateTime startDate;
    private final LocalDateTime endDate; // nullable
    private final Map<ContentId, CourseContent> contents;

    public Course(
        CourseId id,
        String name,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Collection<CourseContent> contents
    ) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.startDate = Objects.requireNonNull(startDate);
        this.endDate = endDate;

        this.contents = new HashMap<>();
        contents.forEach(c -> this.contents.put(c.id(), c));
    }

    public CourseContent contentById(ContentId id) {
        CourseContent content = contents.get(id);
        if (content == null) {
            throw new IllegalArgumentException("Content does not belong to course");
        }
        return content;
    }

    public boolean hasStarted(LocalDateTime at) {
        return !at.isBefore(startDate);
    }

    public boolean hasEnded(LocalDateTime at) {
        return endDate != null && at.isAfter(endDate);
    }

    public CourseId id() {
        return id;
    }

    public String name() {
        return name;
    }

    public LocalDateTime startDate() {
        return startDate;
    }
}
