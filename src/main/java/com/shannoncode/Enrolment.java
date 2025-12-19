package com.shannoncode;

import java.time.LocalDateTime;
import java.util.Objects;

public class Enrolment {

    private final StudentId studentId;
    private final CourseId courseId;
    private final LocalDateTime startDate;
    private final LocalDateTime endDate;

    public Enrolment(
        StudentId studentId,
        CourseId courseId,
        LocalDateTime startDate,
        LocalDateTime endDate
    ) {
        this.studentId = Objects.requireNonNull(studentId);
        this.courseId = Objects.requireNonNull(courseId);
        this.startDate = Objects.requireNonNull(startDate);
        this.endDate = Objects.requireNonNull(endDate);

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Enrolment end date cannot be before start date");
        }
    }

    public boolean isActiveAt(LocalDateTime at) {
        return !at.isBefore(startDate) && !at.isAfter(endDate);
    }

    public StudentId studentId() {
        return studentId;
    }

    public CourseId courseId() {
        return courseId;
    }
}
