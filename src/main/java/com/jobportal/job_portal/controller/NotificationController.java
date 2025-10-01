package com.jobportal.job_portal.controller;

import com.jobportal.job_portal.model.Notification;
import com.jobportal.job_portal.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // Get notifications for a user
    @GetMapping("/{userId}")
    public ResponseEntity<List<Notification>> getNotifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getUserNotifications(userId));
    }

    // Mark notification as read
    @PutMapping("/read/{id}")
    public ResponseEntity<Notification> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markAsRead(id));
    }

    // Create a new notification (for testing / admin)
    @PostMapping("/")
    public ResponseEntity<Notification> createNotification(@RequestParam Long userId,
                                                           @RequestParam String message) {
        return ResponseEntity.ok(notificationService.createNotification(userId, message));
    }
}
