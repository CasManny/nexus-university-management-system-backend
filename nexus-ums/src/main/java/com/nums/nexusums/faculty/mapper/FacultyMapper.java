package com.nums.nexusums.faculty.mapper;

import com.nums.nexusums.faculty.dto.request.CreateFacultyRequest;
import com.nums.nexusums.faculty.dto.response.FacultyDTOResponse;
import com.nums.nexusums.faculty.model.Faculty;
import com.nums.nexusums.user.mapper.LecturerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FacultyMapper {
    private final LecturerMapper lecturerMapper;

    public Faculty toEntity(CreateFacultyRequest request) {
        return Faculty.builder()
                .name(request.name())
                .build();
    }

    public FacultyDTOResponse toResponseDTO(Faculty faculty) {
        var deanResponse = (faculty.getDean() != null)
                ? LecturerMapper.toResponse(faculty.getDean())
                : null;

        return FacultyDTOResponse.builder()
                .id(faculty.getId())
                .name(faculty.getName())
                .dean(deanResponse)
                .build();
    }
}
