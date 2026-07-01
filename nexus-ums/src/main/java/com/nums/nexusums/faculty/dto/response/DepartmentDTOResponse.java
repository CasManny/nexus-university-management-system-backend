package com.nums.nexusums.faculty.dto.response;

import com.nums.nexusums.user.mapper.LecturerMapper;
import lombok.*;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTOResponse {
    private UUID id;
    private String name;
    private String code;
    private LecturerDTOResponse headOfDepartment;
}
