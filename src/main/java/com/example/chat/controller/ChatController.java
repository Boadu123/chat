package com.example.chat.controller;

import com.example.chat.model.DTO.request.CreateMessageRequestDTO;
import com.example.chat.model.DTO.response.MessageResponse;
import com.example.chat.security.CustomUserDetails;
import com.example.chat.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final MessageService messageService;

    @MessageMapping("/chat")
    public void processMessage(@AuthenticationPrincipal CustomUserDetails currentUser,
                               @Payload CreateMessageRequestDTO chatMessage) {

        MessageResponse savedMsg = messageService.saveMessage(currentUser.getUserUuid(), chatMessage);


        messagingTemplate.convertAndSendToUser(
                chatMessage.receiverUuid().toString(),
                "/queue/messages",
                savedMsg
        );
    }
}
