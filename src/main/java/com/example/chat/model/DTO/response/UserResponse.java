package com.example.chat.model.DTO.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponse(
        UUID userUuid,
        String firstName,
        String lastName,
        String email,
        LocalDateTime createdAt
) {}
