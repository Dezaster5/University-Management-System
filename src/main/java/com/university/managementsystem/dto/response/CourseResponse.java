package com.university.managementsystem.dto.response;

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
public class CourseResponse {

    private Long id;
    private String title;
    private Integer credits;
    private int enrolledStudentsCount;
    private int lessonCount;
    private List<StudentSummaryResponse> students;
    private List<LessonResponse> lessons;
}
