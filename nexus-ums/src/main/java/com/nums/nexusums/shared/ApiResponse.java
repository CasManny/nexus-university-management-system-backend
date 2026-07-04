package com.nums.nexusums.shared;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ApiResponse<T> {
    private boolean success;
    private T data;
    private LocalDateTime timestamp;
    private String message;

    public static <T> ApiResponse<T> of(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .data(data)
                .timestamp(LocalDateTime.now())
                .message(message != null ? message : "completed successfully")
                .build();
    }

    // Overload for default message
    public static <T> ApiResponse<T> of(T data) {

        return of(data, "completed successfully");
    }
}
