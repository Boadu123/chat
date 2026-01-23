package com.example.chat.model.DTO.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateMessageRequestDTO(
        @NotNull(message = "Receiver UUID is required")
        UUID receiverUuid,

        @NotBlank(message = "Content is required")
        String content
) {}
