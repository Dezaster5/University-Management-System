package com.university.managementsystem.service;

import com.university.managementsystem.dto.request.CourseCreateRequest;
import com.university.managementsystem.dto.request.LessonCreateRequest;
import com.university.managementsystem.dto.response.CourseResponse;

public interface CourseService {

    CourseResponse createCourse(CourseCreateRequest request);

    CourseResponse addLessonToCourse(Long courseId, LessonCreateRequest request);

    CourseResponse getCourseById(Long id);
}

