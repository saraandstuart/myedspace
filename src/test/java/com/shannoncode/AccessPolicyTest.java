package com.shannoncode;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccessPolicyTest {

    private AccessPolicy accessPolicy;
    private InMemoryEnrolmentProvider enrolmentProvider;
    private Enrolment initialEnrolment;

    private Course course;
    private StudentId studentId;

    private ContentId lessonId;
    private ContentId homeworkId;
    private ContentId prepId;

    @BeforeEach
    void setUp() {
        studentId = new StudentId(UUID.randomUUID());

        lessonId = new ContentId(UUID.randomUUID());
        homeworkId = new ContentId(UUID.randomUUID());
        prepId = new ContentId(UUID.randomUUID());

        course = new Course(
            new CourseId(UUID.randomUUID()),
            "A-Level Biology",
            LocalDateTime.of(2025, 5, 13, 0, 0),
            LocalDateTime.of(2025, 6, 12, 23, 59),
            List.of(
                new Lesson(
                    lessonId,
                    "Cell Structure",
                    LocalDateTime.of(2025, 5, 15, 10, 0)
                ),
                new Homework(
                    homeworkId,
                    "Label a Plant Cell"
                ),
                new PrepMaterial(
                    prepId,
                    "Biology Reading Guide"
                )
            )
        );

        initialEnrolment = new Enrolment(
            studentId,
            course.id(),
            LocalDateTime.of(2025, 5, 1, 0, 0),
            LocalDateTime.of(2025, 5, 30, 23, 59)
        );

        enrolmentProvider = new InMemoryEnrolmentProvider();
        accessPolicy = new AccessPolicy(enrolmentProvider);
    }

    @Test
    void student_CannotAccess_Content_WithoutEnrolment() {
        boolean canAccess = accessPolicy.canStudentAccess(
            studentId,
            course,
            prepId,
            LocalDateTime.of(2025, 5, 13, 9, 0)
        );

        assertFalse(canAccess);
    }

    @Test
    void student_CannotAccess_PrepMaterial_Before_CourseStarts() {
        enrolmentProvider.add(initialEnrolment);

        boolean canAccess = accessPolicy.canStudentAccess(
            studentId,
            course,
            prepId,
            LocalDateTime.of(2025, 5, 12, 23, 59)
        );

        assertFalse(canAccess);
    }

    @Test
    void student_CanAccess_PrepMaterial_OnceCourse_HasStarted() {
        enrolmentProvider.add(initialEnrolment);

        boolean canAccess = accessPolicy.canStudentAccess(
            studentId,
            course,
            prepId,
            LocalDateTime.of(2025, 5, 13, 0, 0)
        );

        assertTrue(canAccess);
    }

    @Test
    void student_CannotAccess_Lesson_After_CourseStarts_But_Before_ScheduledTime() {
        enrolmentProvider.add(initialEnrolment);

        boolean canAccess = accessPolicy.canStudentAccess(
            studentId,
            course,
            lessonId,
            LocalDateTime.of(2025, 5, 15, 9, 59)
        );

        assertFalse(canAccess);
    }

    @Test
    void student_CanAccess_Lesson_At_ScheduledTime() {
        enrolmentProvider.add(initialEnrolment);

        boolean canAccess = accessPolicy.canStudentAccess(
            studentId,
            course,
            lessonId,
            LocalDateTime.of(2025, 5, 15, 10, 0)
        );

        assertTrue(canAccess);
    }

    @Test
    void student_CannotAccess_Homework_After_EnrolmentExpiresEarly() {
        enrolmentProvider.add(new Enrolment(
            studentId,
            course.id(),
            LocalDateTime.of(2025, 5, 1, 0, 0),
            LocalDateTime.of(2025, 5, 20, 23, 59)
        ));

        boolean canAccess = accessPolicy.canStudentAccess(
            studentId,
            course,
            homeworkId,
            LocalDateTime.of(2025, 5, 21, 0, 0)
        );

        assertFalse(canAccess);
    }

    @Test
    void student_CannotAccess_Homework_When_CourseIsRunning_But_EnrolmentEnded() {
        enrolmentProvider.add(new Enrolment(
            studentId,
            course.id(),
            LocalDateTime.of(2025, 5, 1, 0, 0),
            LocalDateTime.of(2025, 5, 20, 23, 59)
        ));

        boolean canAccess = accessPolicy.canStudentAccess(
            studentId,
            course,
            homeworkId,
            LocalDateTime.of(2025, 5, 30, 0, 0)
        );

        assertFalse(canAccess);
    }

    @Test
    void accessing_ContentNotInCourse_ThrowsException() {
        enrolmentProvider.add(initialEnrolment);

        ContentId foreignContentId = new ContentId(UUID.randomUUID());

        assertThrows(
            IllegalArgumentException.class,
            () -> accessPolicy.canStudentAccess(
                studentId,
                course,
                foreignContentId,
                LocalDateTime.of(2025, 5, 15, 12, 0)
            )
        );
    }
}
