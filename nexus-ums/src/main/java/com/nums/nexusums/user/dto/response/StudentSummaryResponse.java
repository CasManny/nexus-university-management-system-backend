package com.nums.nexusums.user.dto.response;

import com.nums.nexusums.shared.Level;
import com.nums.nexusums.user.types.StudentStatus;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Builder
@Data
public class StudentSummaryResponse {
    private UUID studentId;
    private String matricNo;
    private String currentLevel;
    private String fullName;
    private StudentStatus status;
    private String departmentName;
}
