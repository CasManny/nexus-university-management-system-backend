package com.nums.nexusums.user.mapper;

import com.nums.nexusums.user.dto.response.ApplicationDTOResponse;
import com.nums.nexusums.user.model.Application;
import org.springframework.stereotype.Component;

@Component
public class ApplicationMapper {


    public ApplicationDTOResponse toResponse(Application application) {
        return ApplicationDTOResponse.builder()
                .applicationReference(application.getApplicationReference())
                .applicationStatus(application.getApplicationStatus())
                .admissionYear(application.getAdmissionYear())
                .build();
    }
}
