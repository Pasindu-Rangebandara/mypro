package com.example.photograph.repository;

import com.example.photograph.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
    // You can add custom queries later if needed
}
