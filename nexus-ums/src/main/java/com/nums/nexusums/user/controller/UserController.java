package com.nums.nexusums.user.controller;

import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.response.UserEntityResponse;
import com.nums.nexusums.user.model.UserEntity;
import com.nums.nexusums.user.service.UserEntityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(
        name = "User Management",
        description = "Endpoints for authenticated users to manage their account details, update profiles, and view personal data"
)
public class UserController {
    private final UserEntityService userEntityService;

    @GetMapping("/profile")
    @Operation(
            summary = "Retrieve authenticated user profile",
            description = "Returns the profile details of the currently authenticated user."
    )
    public ResponseEntity<ApiResponse<UserEntityResponse>> getProfile(
            @AuthenticationPrincipal UserEntity user) {
        return ResponseEntity.ok(userEntityService.getUserProfile(user));
    }
}
