package com.shannoncode;

import java.time.LocalDateTime;
import java.util.Objects;

public final class Lesson extends CourseContent {

    private final String title;
    private final LocalDateTime scheduledAt;

    public Lesson(ContentId id, String title, LocalDateTime scheduledAt) {
        super(id);
        this.title = Objects.requireNonNull(title);
        this.scheduledAt = Objects.requireNonNull(scheduledAt);
    }

    @Override
    public LocalDateTime availableFrom(Course course) {
        return scheduledAt;
    }
}

