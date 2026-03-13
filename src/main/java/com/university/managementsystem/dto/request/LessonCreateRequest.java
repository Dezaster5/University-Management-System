package com.university.managementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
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
public class LessonCreateRequest {

    @NotBlank(message = "Lesson topic is required")
    @Size(min = 3, max = 150, message = "Lesson topic must be between 3 and 150 characters")
    private String topic;

    @NotNull(message = "Lesson duration is required")
    @Positive(message = "Lesson duration must be greater than zero")
    private Integer duration;
}

