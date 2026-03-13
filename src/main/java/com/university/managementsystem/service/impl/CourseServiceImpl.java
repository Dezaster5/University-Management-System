package com.university.managementsystem.service.impl;

import com.university.managementsystem.dto.request.CourseCreateRequest;
import com.university.managementsystem.dto.request.LessonCreateRequest;
import com.university.managementsystem.dto.response.CourseResponse;
import com.university.managementsystem.entity.Course;
import com.university.managementsystem.entity.Lesson;
import com.university.managementsystem.exception.ResourceNotFoundException;
import com.university.managementsystem.mapper.CourseMapper;
import com.university.managementsystem.mapper.LessonMapper;
import com.university.managementsystem.repository.CourseRepository;
import com.university.managementsystem.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final LessonMapper lessonMapper;

    @Override
    public CourseResponse createCourse(CourseCreateRequest request) {
        Course course = courseMapper.toEntity(request);
        Course savedCourse = courseRepository.save(course);
        return courseMapper.toResponse(savedCourse);
    }

    @Override
    public CourseResponse addLessonToCourse(Long courseId, LessonCreateRequest request) {
        Course course = findCourse(courseId);
        Lesson lesson = lessonMapper.toEntity(request);
        course.addLesson(lesson);
        Course updatedCourse = courseRepository.save(course);
        return courseMapper.toResponse(updatedCourse);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Long id) {
        return courseMapper.toResponse(findCourse(id));
    }

    private Course findCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course with id " + id + " was not found"));
    }
}
