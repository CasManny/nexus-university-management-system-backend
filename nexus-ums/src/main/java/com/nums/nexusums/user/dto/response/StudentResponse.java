package com.nums.nexusums.user.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class StudentResponse {
    private UUID studentId;
    private String matricNo;
    private String currentLevel;
    private String fullName;
}
