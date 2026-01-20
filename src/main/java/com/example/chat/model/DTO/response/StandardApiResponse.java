package com.example.chat.model.DTO.response;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.Instant;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StandardApiResponse<T> {

    private boolean success;
    private String message;
    private T data;

    @Builder.Default
    private String timestamp = Instant.now().toString();

    private List<ValidationError> errors;
    private int statusCode;

    /**
     * Create a success response
     */
    public static <T> StandardApiResponse<T> success(T data, String message, int statusCode) {
        return StandardApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .statusCode(statusCode)
                .build();
    }

    /**
     * Create a success response with a default message
     */
    public static <T> StandardApiResponse<T> success(T data) {
        return success(data, "Operation successful", 200);
    }

    /**
     * Create error response
     */
    public static <T> StandardApiResponse<T> error(String message, int statusCode) {
        return StandardApiResponse.<T>builder()
                .success(false)
                .message(message)
                .statusCode(statusCode)
                .build();
    }

    /**
     * Create validation error response
     */
    public static <T> StandardApiResponse<T> validationError(List<ValidationError> errors) {
        return StandardApiResponse.<T>builder()
                .success(false)
                .message("Validation failed")
                .errors(errors)
                .statusCode(400)
                .build();
    }

    /**
     * Validation Error structure
     */
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter
    public static class ValidationError {
        private String field;
        private String message;
        private Object rejectedValue;
    }
}

