package com.nums.nexusums.user.mapper;

import com.nums.nexusums.user.dto.response.ApplicationDTOResponse;
import com.nums.nexusums.user.dto.response.ApplicationDetails;
import com.nums.nexusums.user.model.Application;
import org.springframework.stereotype.Component;

@Component
public class ApplicationMapper {


    public ApplicationDTOResponse toResponse(Application application) {
        return ApplicationDTOResponse.builder()
                .applicationReference(application.getApplicationReference())
                .applicationStatus(application.getApplicationStatus())
                .admissionYear(application.getAdmissionYear())
                .programId(application.getProgrammeApplied().getId())
                .programTitle(application.getProgrammeApplied().getName())
                .build();
    }

    public ApplicationDetails toDetails(Application application) {
        return ApplicationDetails.builder()
                .admissionYear(application.getAdmissionYear())
                .applicationStatus(application.getApplicationStatus())
                .applicationReference(application.getApplicationReference())
                .id(application.getId())
                .dateApplied(application.getCreatedAt())
                .jambResultUrl(application.getJambResultUrl())
                .necoResultUrl(application.getNecoResultUrl())
                .waecResultUrl(application.getWaecResultUrl())
                .fullName(application.getUser().getFullName())
                .primarySchoolResultUrl(application.getPrimarySchoolResultUrl())
                .programName(application.getProgrammeApplied().getName())
                .build();
    }
}
