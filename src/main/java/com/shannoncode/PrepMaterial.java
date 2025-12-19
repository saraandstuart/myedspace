package com.shannoncode;

import java.time.LocalDateTime;
import java.util.Objects;

public final class PrepMaterial extends CourseContent {

    private final String description;

    public PrepMaterial(ContentId id, String description) {
        super(id);
        this.description = Objects.requireNonNull(description);
    }

    @Override
    public LocalDateTime availableFrom(Course course) {
        return course.startDate();
    }
}

