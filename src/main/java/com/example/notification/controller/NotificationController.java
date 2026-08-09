package com.example.notification.controller;

import org.springframework.web.bind.annotation.*;
import com.example.notification.dto.NotificationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.notification.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    @Autowired
    private NotificationService notificationService;

    @GetMapping
    public List<NotificationDTO> getAllNotifications() {
        return notificationService.getAllNotifications(); // Updated with service call
    }

    @PostMapping
    public void createNotification(@RequestBody NotificationDTO notification) {
        notificationService.createNotification(notification); // Updated with service call
    }
}