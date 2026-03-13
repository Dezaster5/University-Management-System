package com.university.managementsystem.mapper;

import com.university.managementsystem.dto.request.CourseCreateRequest;
import com.university.managementsystem.dto.response.CourseResponse;
import com.university.managementsystem.dto.response.LessonResponse;
import com.university.managementsystem.dto.response.StudentSummaryResponse;
import com.university.managementsystem.entity.Course;
import com.university.managementsystem.entity.Lesson;
import com.university.managementsystem.entity.Student;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    private final LessonMapper lessonMapper;

    public CourseMapper(LessonMapper lessonMapper) {
        this.lessonMapper = lessonMapper;
    }

    public Course toEntity(CourseCreateRequest request) {
        Course course = Course.builder()
                .title(normalize(request.getTitle()))
                .credits(request.getCredits())
                .build();

        if (request.getLessons() != null) {
            request.getLessons().stream()
                    .map(lessonMapper::toEntity)
                    .forEach(course::addLesson);
        }

        return course;
    }

    public CourseResponse toResponse(Course course) {
        List<StudentSummaryResponse> students = course.getStudents().stream()
                .sorted(Comparator.comparing(Student::getId))
                .map(this::toStudentSummary)
                .toList();

        List<LessonResponse> lessons = course.getLessons().stream()
                .sorted(Comparator.comparing(Lesson::getId))
                .map(lessonMapper::toResponse)
                .toList();

        return CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .credits(course.getCredits())
                .enrolledStudentsCount(students.size())
                .lessonCount(lessons.size())
                .students(students)
                .lessons(lessons)
                .build();
    }

    private StudentSummaryResponse toStudentSummary(Student student) {
        return StudentSummaryResponse.builder()
                .id(student.getId())
                .fullName(student.getFirstName() + " " + student.getLastName())
                .email(student.getEmail())
                .build();
    }

    private String normalize(String value) {
        return value == null ? null : value.trim();
    }
}

