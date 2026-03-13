package com.university.managementsystem.service;

import com.university.managementsystem.dto.request.StudentCreateRequest;
import com.university.managementsystem.dto.response.StudentResponse;

public interface StudentService {

    StudentResponse createStudent(StudentCreateRequest request);

    StudentResponse assignStudentToCourse(Long studentId, Long courseId);

    StudentResponse getStudentById(Long id);

    void deleteStudent(Long id);
}

