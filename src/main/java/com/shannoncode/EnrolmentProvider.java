package com.shannoncode;

import java.time.LocalDateTime;

public interface EnrolmentProvider {
    Enrolment findFor(
        StudentId studentId,
        CourseId courseId,
        LocalDateTime at
    );
}

