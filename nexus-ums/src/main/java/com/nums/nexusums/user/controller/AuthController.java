package com.nums.nexusums.user.controller;

import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.RegisterRequest;
import com.nums.nexusums.user.dto.request.LoginRequest;
import com.nums.nexusums.user.dto.response.AuthResponse;
import com.nums.nexusums.user.dto.response.UserEntityResponse;
import com.nums.nexusums.user.model.UserEntity;
import com.nums.nexusums.user.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/auth")
@Tag(
        name = "Authentication",
        description = "Endpoints for user registration, authentication, and profile management"
)
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(
            summary = "Authenticate a user",
            description = "Validates user credentials and returns an access token upon successful authentication."
    )
    ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.loginUser(request));
    }

    @PostMapping("/register")
    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account and generates a unique application reference."
    )
    ResponseEntity<ApiResponse<UserEntityResponse>> register(
            @Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.registerUser(request));
    }

    @GetMapping("/profile")
    @Operation(
            summary = "Retrieve authenticated user profile",
            description = "Returns the profile details of the currently authenticated user."
    )
    ResponseEntity<ApiResponse<UserEntityResponse>> getProfile(
            @AuthenticationPrincipal UserEntity user) {
        return ResponseEntity.ok(authService.getUserProfile(user));
    }
}