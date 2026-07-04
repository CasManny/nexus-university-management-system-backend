package com.nums.nexusums.shared;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.domain.Page;
import java.time.LocalDateTime;
import java.util.Collection;

@Data
@Builder
public class ApiPaginatedResponse<T> {
    private boolean success;
    private Collection<T> data;
    private PaginationMetadata pagination;
    private LocalDateTime timestamp;
    private String message;

    @Data
    @Builder
    public static class PaginationMetadata {
        private int page;            // Standard name for current page index
        private int size;            // Standard name for page limit size
        private long totalElements;  // Total matching rows in database
        private int totalPages;      // Total calculated pages
        private boolean isFirst;     // Helps frontend disable "Previous" button
        private boolean isLast;      // Helps frontend disable "Next" button
    }

    /**
     * Industry Standard Factory Method: Directly maps Spring Data Page to your API format.
     */
    public static <T> ApiPaginatedResponse<T> fromPage(Page<T> data, String message) {
        PaginationMetadata metadata = PaginationMetadata.builder()
                .page(data.getNumber())
                .size(data.getSize())
                .totalElements(data.getTotalElements())
                .totalPages(data.getTotalPages())
                .isFirst(data.isFirst())
                .isLast(data.isLast())
                .build();

        return ApiPaginatedResponse.<T>builder()
                .success(true)
                .data(data.getContent()) // Automatically extracts List<T>
                .pagination(metadata)
                .timestamp(LocalDateTime.now())
                .message(message != null ? message : "Data fetched successfully")
                .build();
    }

    // Overload for default message
    public static <T> ApiPaginatedResponse<T> fromPage(Page<T> springPage) {
        return fromPage(springPage, "Data fetched successfully");
    }
}
