package com.nums.nexusums.user.dto.response;

import com.nums.nexusums.user.types.ApplicationStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class ApplicationDetails {
    private UUID id;
    private String applicationReference;
    private int admissionYear;
    private ApplicationStatus applicationStatus;
    private String jambResultUrl;
    private String primarySchoolResultUrl;
    private String waecResultUrl;
    private String necoResultUrl;
    private LocalDateTime dateApplied;
    private String fullName;
    private String programName;
}
