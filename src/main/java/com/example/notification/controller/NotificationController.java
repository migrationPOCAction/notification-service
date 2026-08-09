package com.example.notification.controller;

import org.springframework.web.bind.annotation.*;
import com.example.notification.dto.NotificationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.notification.service.NotificationService;
import com.example.notification.exception.NotificationNotFoundException;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    @Autowired
    private NotificationService notificationService;

    @GetMapping("/{id}")
    public NotificationDTO getNotificationById(@PathVariable Long id) {
        return notificationService.getNotificationById(id)
                .orElseThrow(() -> new NotificationNotFoundException("Notification not found"));
    }
}