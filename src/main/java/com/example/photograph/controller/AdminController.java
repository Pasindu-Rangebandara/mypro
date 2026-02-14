package com.example.photograph.controller;

import com.example.photograph.service.MessageService;
import com.example.photograph.service.PhotographerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final MessageService messageService;

    public AdminController(MessageService messageService) {
        this.messageService = messageService;
    }

    // Show all messages to admin
    @GetMapping("/messages")
    public String adminMessages(Model model) {
        model.addAttribute("messages", messageService.getAllMessages());
        return "admin/messages"; // create this Thymeleaf page
    }

    // Mark as read
    @PostMapping("/messages/read/{id}")
    public String markMessageRead(@PathVariable Long id) {
        messageService.markAsRead(id);
        return "redirect:/admin/messages";
    }

    // Delete message
    @PostMapping("/messages/delete/{id}")
    public String deleteMessage(@PathVariable Long id) {
        messageService.deleteMessage(id);
        return "redirect:/admin/messages";
    }

    // Instead of hard delete, call soft delete
    @GetMapping("/photographer/delete/{id}")
    public String deletePhotographer(@PathVariable Long id) {
        photographerService.softDeletePhotographer(id); // soft delete
        return "redirect:/admin/photographers";
    }


}
