package com.university.managementsystem.controller;

import com.university.managementsystem.dto.common.ApiResponse;
import com.university.managementsystem.dto.request.CourseCreateRequest;
import com.university.managementsystem.dto.request.LessonCreateRequest;
import com.university.managementsystem.dto.response.CourseResponse;
import com.university.managementsystem.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
@Tag(name = "Courses", description = "Operations for managing courses and lessons")
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    @Operation(summary = "Create a course with optional lessons")
    public ResponseEntity<ApiResponse<CourseResponse>> createCourse(@Valid @RequestBody CourseCreateRequest request) {
        CourseResponse response = courseService.createCourse(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED, "Course created successfully", response));
    }

    @PostMapping("/{courseId}/lessons")
    @Operation(summary = "Add a lesson to a course")
    public ResponseEntity<ApiResponse<CourseResponse>> addLessonToCourse(
            @PathVariable Long courseId,
            @Valid @RequestBody LessonCreateRequest request
    ) {
        CourseResponse response = courseService.addLessonToCourse(courseId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED, "Lesson added to course successfully", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a course by id")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourseById(@PathVariable Long id) {
        CourseResponse response = courseService.getCourseById(id);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Course retrieved successfully", response));
    }
}

