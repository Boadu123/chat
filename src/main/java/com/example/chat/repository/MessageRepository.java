package com.example.chat.repository;

import com.example.chat.model.entities.Message;
import com.example.chat.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {
    List<Message> findAllBySenderAndReceiverOrReceiverAndSenderOrderByCreatedAtAsc(
            User sender, User receiver, User receiverReversed, User senderReversed);
}
