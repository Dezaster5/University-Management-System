package com.university.managementsystem.service.impl;

import com.university.managementsystem.dto.request.StudentCreateRequest;
import com.university.managementsystem.dto.response.StudentResponse;
import com.university.managementsystem.entity.Course;
import com.university.managementsystem.entity.Student;
import com.university.managementsystem.exception.BusinessLogicException;
import com.university.managementsystem.exception.ResourceNotFoundException;
import com.university.managementsystem.mapper.StudentMapper;
import com.university.managementsystem.repository.CourseRepository;
import com.university.managementsystem.repository.StudentRepository;
import com.university.managementsystem.service.StudentService;
import java.util.LinkedHashSet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;

    @Override
    public StudentResponse createStudent(StudentCreateRequest request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        if (studentRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new BusinessLogicException("A student with email '" + normalizedEmail + "' already exists");
        }

        Student student = studentMapper.toEntity(request);
        Student savedStudent = studentRepository.save(student);
        return studentMapper.toResponse(savedStudent);
    }

    @Override
    public StudentResponse assignStudentToCourse(Long studentId, Long courseId) {
        Student student = findStudent(studentId);
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course with id " + courseId + " was not found"));

        if (student.getCourses().contains(course)) {
            throw new BusinessLogicException("Student " + studentId + " is already enrolled in course " + courseId);
        }

        student.enrollInCourse(course);
        Student updatedStudent = studentRepository.save(student);
        return studentMapper.toResponse(updatedStudent);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {
        return studentMapper.toResponse(findStudent(id));
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = findStudent(id);

        for (Course course : new LinkedHashSet<>(student.getCourses())) {
            student.withdrawFromCourse(course);
        }

        studentRepository.delete(student);
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " was not found"));
    }
}

