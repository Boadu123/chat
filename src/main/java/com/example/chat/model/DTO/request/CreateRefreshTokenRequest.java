package com.example.chat.model.DTO.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateRefreshTokenRequest(
        @NotNull(message = "CustomUserDetails UUID is required")
        UUID userUuid,

        @NotBlank(message = "Token is required")
        String token,

        @NotNull(message = "Expires at is required")
        @FutureOrPresent(message = "Expires at must be in the present or future")
        LocalDateTime expiresAt
) {}
