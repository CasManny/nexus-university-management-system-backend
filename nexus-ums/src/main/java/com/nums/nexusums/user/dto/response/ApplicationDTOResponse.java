package com.nums.nexusums.user.dto.response;

import com.nums.nexusums.user.types.ApplicationStatus;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ApplicationDTOResponse {
    private String applicationReference;
    private ApplicationStatus applicationStatus;
    private int admissionYear;
    private UUID programId;
    private String programTitle;
}
