package com.example.photograph.service;

import com.example.photograph.model.Message;
import com.example.photograph.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message saveMessage(Message message) {
        return messageRepository.save(message);
    }

    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }

    public void markAsRead(Long id) {
        messageRepository.findById(id).ifPresent(msg -> {
            msg.setReadStatus(true);
            messageRepository.save(msg);
        });
    }
}
