package com.university.managementsystem.controller;

import com.university.managementsystem.dto.common.ApiResponse;
import com.university.managementsystem.dto.request.StudentCreateRequest;
import com.university.managementsystem.dto.response.StudentResponse;
import com.university.managementsystem.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
@Tag(name = "Students", description = "Operations for managing students and student profiles")
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    @Operation(summary = "Create a student with a profile")
    public ResponseEntity<ApiResponse<StudentResponse>> createStudent(@Valid @RequestBody StudentCreateRequest request) {
        StudentResponse response = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED, "Student created successfully", response));
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    @Operation(summary = "Assign a student to a course")
    public ResponseEntity<ApiResponse<StudentResponse>> assignStudentToCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId
    ) {
        StudentResponse response = studentService.assignStudentToCourse(studentId, courseId);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Student assigned to course successfully", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a student by id")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentById(@PathVariable Long id) {
        StudentResponse response = studentService.getStudentById(id);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Student retrieved successfully", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student and the linked profile")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Student deleted successfully", null));
    }
}

