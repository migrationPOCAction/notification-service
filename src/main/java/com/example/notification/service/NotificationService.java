package com.example.notification.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.example.notification.dto.NotificationDTO;

@Service
public class NotificationService {
    public List<NotificationDTO> getAllNotifications() {
        return new ArrayList<>(); // Placeholder for actual implementation
    }

    public void createNotification(NotificationDTO notification) {
        // Placeholder for creating a notification
    }
}