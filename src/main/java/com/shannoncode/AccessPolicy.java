package com.shannoncode;

import java.time.LocalDateTime;

public final class AccessPolicy {

    private final EnrolmentProvider enrolmentProvider;

    public AccessPolicy(EnrolmentProvider enrolmentProvider) {
        this.enrolmentProvider = enrolmentProvider;
    }

    public boolean canStudentAccess(
        StudentId studentId,
        Course course,
        ContentId contentId,
        LocalDateTime at
    ) {
        Enrolment enrolment = enrolmentProvider.findFor(studentId, course.id(), at);

        if (enrolment == null) {
            return false;
        }

        if (!course.hasStarted(at)) {
            return false;
        }

        if (course.hasEnded(at)) {
            return false;
        }

        CourseContent content = course.contentById(contentId);

        return !at.isBefore(content.availableFrom(course));
    }
}
