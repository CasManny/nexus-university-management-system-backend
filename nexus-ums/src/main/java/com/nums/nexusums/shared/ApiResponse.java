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
}
