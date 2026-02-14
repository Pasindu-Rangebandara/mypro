package com.example.photograph.controller;

import com.example.photograph.model.Message;
import com.example.photograph.service.MessageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    // Handle form submission
    @PostMapping("/contact")
    public String submitMessage(@RequestParam String name,
                                @RequestParam String email,
                                @RequestParam String subject,
                                @RequestParam String message,
                                Model model) {
        Message msg = new Message(name, email, subject, message);
        messageService.saveMessage(msg);
        model.addAttribute("success", "Message sent successfully!");
        return "contact";
    }
}
