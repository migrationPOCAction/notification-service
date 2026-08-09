package com.example.notification.service;

import org.springframework.stereotype.Service;
import java.util.Optional;
import com.example.notification.dto.NotificationDTO;
import com.example.notification.exception.NotificationNotFoundException;

@Service
public class NotificationService {
    public Optional<NotificationDTO> getNotificationById(Long id) {
        // Placeholder for actual implementation
        return Optional.empty();
    }
}