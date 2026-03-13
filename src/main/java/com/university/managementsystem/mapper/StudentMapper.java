package com.university.managementsystem.mapper;

import com.university.managementsystem.dto.request.StudentCreateRequest;
import com.university.managementsystem.dto.response.CourseSummaryResponse;
import com.university.managementsystem.dto.response.StudentResponse;
import com.university.managementsystem.entity.Course;
import com.university.managementsystem.entity.Student;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    private final StudentProfileMapper studentProfileMapper;

    public StudentMapper(StudentProfileMapper studentProfileMapper) {
        this.studentProfileMapper = studentProfileMapper;
    }

    public Student toEntity(StudentCreateRequest request) {
        Student student = Student.builder()
                .firstName(normalize(request.getFirstName()))
                .lastName(normalize(request.getLastName()))
                .email(normalize(request.getEmail()).toLowerCase())
                .build();

        student.setProfile(studentProfileMapper.toEntity(request.getProfile()));
        return student;
    }

    public StudentResponse toResponse(Student student) {
        List<CourseSummaryResponse> courses = student.getCourses().stream()
                .sorted(Comparator.comparing(Course::getTitle))
                .map(this::toCourseSummary)
                .toList();

        return StudentResponse.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .fullName(student.getFirstName() + " " + student.getLastName())
                .email(student.getEmail())
                .enrolledCoursesCount(courses.size())
                .profile(studentProfileMapper.toResponse(student.getProfile()))
                .courses(courses)
                .build();
    }

    private CourseSummaryResponse toCourseSummary(Course course) {
        return CourseSummaryResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .credits(course.getCredits())
                .lessonCount(course.getLessons().size())
                .build();
    }

    private String normalize(String value) {
        return value == null ? null : value.trim();
    }
}
