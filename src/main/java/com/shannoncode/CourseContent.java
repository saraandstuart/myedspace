package com.shannoncode;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class CourseContent {

    private final ContentId id;

    protected CourseContent(ContentId id) {
        this.id = Objects.requireNonNull(id);
    }

    public ContentId id() {
        return id;
    }

    public abstract LocalDateTime availableFrom(Course course);
}

