package com.nums.nexusums.user.service;

import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.ChangePasswordRequest;
import com.nums.nexusums.user.dto.response.UserEntityResponse;
import com.nums.nexusums.user.model.UserEntity;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserEntityService extends UserDetailsService {
    ApiResponse<UserEntityResponse> getUserProfile(UserEntity user);
    UserEntity getCurrentUser();
}
