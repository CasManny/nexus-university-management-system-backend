package com.nums.nexusums.user.service;

import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.ApplicationRequest;
import com.nums.nexusums.user.dto.response.ApplicationDTOResponse;
import org.springframework.data.domain.Pageable;

public interface ApplicationService {
    ApiResponse<ApplicationDTOResponse> applyToProgram(ApplicationRequest request);
    ApiPaginatedResponse<ApplicationDTOResponse> getApplicationStatus(Pageable pageable);
}
