package com.example.chat.service;

import com.example.chat.model.DTO.request.CreateMessageRequestDTO;
import com.example.chat.model.DTO.response.MessageResponse;
import com.example.chat.model.entities.Message;
import com.example.chat.model.entities.User;
import com.example.chat.repository.MessageRepository;
import com.example.chat.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    @Transactional
    public MessageResponse saveMessage(UUID senderId, CreateMessageRequestDTO request) {
        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        User receiver = userRepository.findById(request.receiverUuid())
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        Message message = Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(request.content())
                .build();

        Message savedMessage = messageRepository.save(message);

        return new MessageResponse(
                savedMessage.getMessageUuid(),
                sender.getUserUuid(),
                receiver.getUserUuid(),
                savedMessage.getContent(),
                savedMessage.getCreatedAt()
        );
    }
}
