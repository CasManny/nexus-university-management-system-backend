package com.nums.nexusums.user.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginRequest {
    @NotBlank(message = "Email is required")
    @Email(message = "Email format not supported")
    private String email;

    @NotBlank(message = "Email is required")
    private String password;
}
