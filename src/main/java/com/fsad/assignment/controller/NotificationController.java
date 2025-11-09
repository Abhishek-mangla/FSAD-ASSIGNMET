package com.fsad.assignment.controller;
import com.fsad.assignment.model.NotificationDTO;
import com.fsad.assignment.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
  private final NotificationService notificationService;
  public NotificationController(NotificationService notificationService) {
    this.notificationService = notificationService;
  }
  @GetMapping("/overdue")
  public ResponseEntity<List<NotificationDTO>> getOverdueNotifications() {
    return ResponseEntity.ok(notificationService.getUnreadNotifications());
  }
}