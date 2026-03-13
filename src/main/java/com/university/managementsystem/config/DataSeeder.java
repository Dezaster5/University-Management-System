package com.university.managementsystem.config;

import com.university.managementsystem.dto.request.CourseCreateRequest;
import com.university.managementsystem.dto.request.LessonCreateRequest;
import com.university.managementsystem.dto.request.StudentCreateRequest;
import com.university.managementsystem.dto.request.StudentProfileRequest;
import com.university.managementsystem.dto.response.CourseResponse;
import com.university.managementsystem.dto.response.StudentResponse;
import com.university.managementsystem.repository.CourseRepository;
import com.university.managementsystem.repository.StudentRepository;
import com.university.managementsystem.service.CourseService;
import com.university.managementsystem.service.StudentService;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final CourseService courseService;
    private final StudentService studentService;

    @Override
    public void run(String... args) {
        if (courseRepository.count() > 0 || studentRepository.count() > 0) {
            return;
        }

        CourseResponse javaCourse = courseService.createCourse(CourseCreateRequest.builder()
                .title("Advanced Java Programming")
                .credits(5)
                .lessons(List.of(
                        LessonCreateRequest.builder().topic("Streams and Lambdas").duration(90).build(),
                        LessonCreateRequest.builder().topic("Spring Boot Essentials").duration(120).build()
                ))
                .build());

        CourseResponse databaseCourse = courseService.createCourse(CourseCreateRequest.builder()
                .title("Database Systems")
                .credits(4)
                .lessons(List.of(
                        LessonCreateRequest.builder().topic("Relational Modeling").duration(80).build(),
                        LessonCreateRequest.builder().topic("Normalization Workshop").duration(70).build()
                ))
                .build());

        StudentResponse amina = studentService.createStudent(StudentCreateRequest.builder()
                .firstName("Amina")
                .lastName("Suleimen")
                .email("amina.suleimen@example.com")
                .profile(StudentProfileRequest.builder()
                        .address("12 Student Avenue, Qyzylorda")
                        .phone("+7-701-555-1001")
                        .birthDate(LocalDate.of(2003, 4, 18))
                        .build())
                .build());

        StudentResponse daniel = studentService.createStudent(StudentCreateRequest.builder()
                .firstName("Daniel")
                .lastName("Walker")
                .email("daniel.walker@example.com")
                .profile(StudentProfileRequest.builder()
                        .address("45 Campus Street, Almaty")
                        .phone("+7-701-555-2002")
                        .birthDate(LocalDate.of(2002, 11, 6))
                        .build())
                .build());

        studentService.assignStudentToCourse(amina.getId(), javaCourse.getId());
        studentService.assignStudentToCourse(amina.getId(), databaseCourse.getId());
        studentService.assignStudentToCourse(daniel.getId(), databaseCourse.getId());

        log.info("Seeded demo data: {} students and {} courses", studentRepository.count(), courseRepository.count());
    }
}

