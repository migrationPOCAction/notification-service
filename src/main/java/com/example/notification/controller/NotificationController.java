package com.example.notification.controller;

import org.springframework.web.bind.annotation.*;
import com.example.notification.dto.NotificationDTO;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    @GetMapping
    public List<NotificationDTO> getAllNotifications() {
        return new ArrayList<>(); // Placeholder for actual implementation
    }

    @PostMapping
    public void createNotification(@RequestBody NotificationDTO notification) {
        // Placeholder for creating a notification
    }
}