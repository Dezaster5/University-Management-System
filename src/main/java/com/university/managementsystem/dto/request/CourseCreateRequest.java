package com.university.managementsystem.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseCreateRequest {

    @NotBlank(message = "Course title is required")
    @Size(min = 2, max = 150, message = "Course title must be between 2 and 150 characters")
    private String title;

    @NotNull(message = "Credits are required")
    @Positive(message = "Credits must be greater than zero")
    private Integer credits;

    @Valid
    @Builder.Default
    private List<LessonCreateRequest> lessons = new ArrayList<>();
}
