package com.nums.nexusums.user.service.impl;

import com.nums.nexusums.exception.BadRequestException;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.repository.ProgramRepository;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.shared.util.ApplicationReferenceGenerator;
import com.nums.nexusums.user.dto.request.ApplicationRequest;
import com.nums.nexusums.user.dto.response.ApplicationDTOResponse;
import com.nums.nexusums.user.mapper.ApplicationMapper;
import com.nums.nexusums.user.model.Application;
import com.nums.nexusums.user.model.UserEntity;
import com.nums.nexusums.user.repository.ApplicationRepository;
import com.nums.nexusums.user.service.ApplicationService;
import com.nums.nexusums.user.service.UserEntityService;
import com.nums.nexusums.user.types.ApplicationStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final UserEntityService userEntityService;
    private final ProgramRepository programRepository;
    private final ApplicationMapper applicationMapper;

    @Override
    public ApiResponse<ApplicationDTOResponse> applyToProgram(ApplicationRequest request) {
        UserEntity currentUser = userEntityService.getCurrentUser();

        boolean userAlreadyAppliedThisYear = applicationRepository.existsByUserIdAndAdmissionYear(currentUser.getId(), LocalDate.now().getYear());
        if(userAlreadyAppliedThisYear) {
            throw new BadRequestException("You have already submitted an application for this admission year.");
        }

        Program program = programRepository.findById(request.programmeId())
                .orElseThrow(() -> new BadRequestException("Program not found with ID: " + request.programmeId()));

        String referenceNumber = generateUniqueApplicationReferenceNumber();

        Application newApplication = Application.builder()
                .jambResultUrl(request.jambResultUrl())
                .primarySchoolResultUrl(request.primarySchoolResultUrl())
                .waecResultUrl(request.waecResultUrl())
                .necoResultUrl(request.necoResultUrl())
                .admissionYear(LocalDate.now().getYear())
                .applicationStatus(ApplicationStatus.PENDING)
                .applicationReference(referenceNumber)
                .programmeApplied(program)
                .user(currentUser)
                .build();


        Application savedApplication = applicationRepository.save(newApplication);
        ApplicationDTOResponse response = applicationMapper.toResponse(savedApplication);
        return ApiResponse.of(response, "successfully applied");
    }

    @Override
    public ApiPaginatedResponse<ApplicationDTOResponse> getApplicationStatus(Pageable pageable) {
        UserEntity currentUser = userEntityService.getCurrentUser();
        Page<Application> applications = applicationRepository.findByUserId(currentUser.getId(), pageable);
        Page<ApplicationDTOResponse> responses = applications.map(applicationMapper::toResponse);

        return ApiPaginatedResponse.fromPage(responses, "Applications fetched");
    }

    private String generateUniqueApplicationReferenceNumber() {
        String referenceNumber;
        boolean exists;

        do {
            referenceNumber = ApplicationReferenceGenerator.generate();
            exists = applicationRepository.existsByApplicationReference(referenceNumber);
        } while(exists);
        return referenceNumber;
    }
}
