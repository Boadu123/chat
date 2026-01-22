package com.example.chat.model.DTO.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateRefreshTokenRequest(
        @NotBlank(message = "Token is required")
        String token
) {}
