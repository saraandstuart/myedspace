package com.shannoncode;

import java.util.Objects;
import java.util.UUID;

public record CourseId(UUID value) {
    public CourseId {
        Objects.requireNonNull(value);
    }
}
