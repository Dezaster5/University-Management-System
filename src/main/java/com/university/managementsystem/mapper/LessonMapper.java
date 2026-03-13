package com.university.managementsystem.mapper;

import com.university.managementsystem.dto.request.LessonCreateRequest;
import com.university.managementsystem.dto.response.LessonResponse;
import com.university.managementsystem.entity.Lesson;
import org.springframework.stereotype.Component;

@Component
public class LessonMapper {

    public Lesson toEntity(LessonCreateRequest request) {
        if (request == null) {
            return null;
        }

        return Lesson.builder()
                .topic(normalize(request.getTopic()))
                .duration(request.getDuration())
                .build();
    }

    public LessonResponse toResponse(Lesson lesson) {
        if (lesson == null) {
            return null;
        }

        return LessonResponse.builder()
                .id(lesson.getId())
                .topic(lesson.getTopic())
                .duration(lesson.getDuration())
                .build();
    }

    private String normalize(String value) {
        return value == null ? null : value.trim();
    }
}

