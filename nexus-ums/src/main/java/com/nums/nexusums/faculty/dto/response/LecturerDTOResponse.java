package com.nums.nexusums.faculty.dto.response;

import com.nums.nexusums.user.types.StaffDesignation;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LecturerDTOResponse {
    private UUID id;
    private String staffId;
    private String designation;
    private String fullName;
    private String departmentName;
}
