package com.university.managementsystem.mapper;

import com.university.managementsystem.dto.request.StudentProfileRequest;
import com.university.managementsystem.dto.response.StudentProfileResponse;
import com.university.managementsystem.entity.StudentProfile;
import org.springframework.stereotype.Component;

@Component
public class StudentProfileMapper {

    public StudentProfile toEntity(StudentProfileRequest request) {
        if (request == null) {
            return null;
        }

        return StudentProfile.builder()
                .address(normalize(request.getAddress()))
                .phone(normalize(request.getPhone()))
                .birthDate(request.getBirthDate())
                .build();
    }

    public StudentProfileResponse toResponse(StudentProfile profile) {
        if (profile == null) {
            return null;
        }

        return StudentProfileResponse.builder()
                .id(profile.getId())
                .address(profile.getAddress())
                .phone(profile.getPhone())
                .birthDate(profile.getBirthDate())
                .build();
    }

    private String normalize(String value) {
        return value == null ? null : value.trim();
    }
}

