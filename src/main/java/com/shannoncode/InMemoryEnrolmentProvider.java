package com.shannoncode;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class InMemoryEnrolmentProvider implements EnrolmentProvider {

    private record StudentCourseKey(StudentId studentId, CourseId courseId) {
        public StudentCourseKey {
            Objects.requireNonNull(studentId);
            Objects.requireNonNull(courseId);
        }
    }

    private final Map<StudentCourseKey, Enrolment> enrolments = new HashMap<>();

    public void add(Enrolment enrolment) {
        Objects.requireNonNull(enrolment);

        StudentCourseKey key = new StudentCourseKey(enrolment.studentId(), enrolment.courseId());

        enrolments.put(key, enrolment);
    }

    @Override
    public Enrolment findFor(
        StudentId studentId,
        CourseId courseId,
        LocalDateTime at
    ) {
        StudentCourseKey key = new StudentCourseKey(studentId, courseId);

        Enrolment enrolment = enrolments.get(key);

        if (enrolment == null) {
            return null;
        }

        return enrolment.isActiveAt(at) ? enrolment : null;
    }
}
