package com.example.chat.mapper;

import com.example.chat.model.DTO.request.CreateMessageRequestDTO;
import com.example.chat.model.DTO.response.MessageResponse;
import com.example.chat.model.entities.Message;
import com.example.chat.model.entities.User;

public class MessageMapper {

    public static Message toEntity(CreateMessageRequestDTO request, User sender, User receiver) {
        return Message.builder()
                .messageUuid(java.util.UUID.randomUUID())
                .sender(sender)
                .receiver(receiver)
                .content(request.content())
                .build();
    }

    public static MessageResponse toResponse(Message entity) {
        return new MessageResponse(
                entity.getMessageUuid(),
                entity.getSender().getUserUuid(),
                entity.getReceiver().getUserUuid(),
                entity.getContent(),
                entity.getCreatedAt()
        );
    }
}