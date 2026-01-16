package com.example.chat.model.DTO.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record MessageResponse(
        UUID messageUuid,
        UUID senderUuid,
        UUID receiverUuid,
        String content,
        LocalDateTime createdAt
) {}
