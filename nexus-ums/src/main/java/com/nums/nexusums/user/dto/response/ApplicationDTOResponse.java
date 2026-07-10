package com.nums.nexusums.user.dto.response;

import com.nums.nexusums.user.types.ApplicationStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApplicationDTOResponse {
    private String applicationReference;
    private ApplicationStatus applicationStatus;
    private int admissionYear;
}
