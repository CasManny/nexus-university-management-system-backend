package com.nums.nexusums.faculty.mapper;

import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.faculty.model.Course;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CourseMapper {
    private final ProgramMapper programMapper;

    public CourseDTOResponse toResponse(Course course) {
        var program = (course.getProgram() != null)
                ? programMapper.toResponse(course.getProgram())
                : null;

        return CourseDTOResponse.builder()
                .code(course.getCode())
                .title(course.getTitle())
                .level(course.getLevel())
                .program(program)
                .semester(course.getSemester().getDisplaySemester())
                .build();
    }
}
