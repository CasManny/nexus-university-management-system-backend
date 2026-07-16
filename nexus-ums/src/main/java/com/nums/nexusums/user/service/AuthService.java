package com.nums.nexusums.user.service;

import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.ChangePasswordRequest;
import com.nums.nexusums.user.dto.request.RegisterRequest;
import com.nums.nexusums.user.dto.request.LoginRequest;
import com.nums.nexusums.user.dto.response.AuthResponse;
import com.nums.nexusums.user.dto.response.UserEntityResponse;

public interface AuthService {
    AuthResponse loginUser(LoginRequest request);
    ApiResponse<UserEntityResponse> registerUser(RegisterRequest request);
    ApiResponse<String> changePassword(ChangePasswordRequest request);
}
