package com.fsad.assignment.service;
import com.fsad.assignment.model.Notification;
import com.fsad.assignment.model.NotificationDTO;
import com.fsad.assignment.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class NotificationService {
  private final NotificationRepository notificationRepository;
  public NotificationService(NotificationRepository notificationRepository) {
    this.notificationRepository = notificationRepository;
  }
  public List<NotificationDTO> getUnreadNotifications() {
    return notificationRepository.findByReadFlagFalse()
            .stream()
            .map(n -> new NotificationDTO(n.getId(), n.getMessage(), n.getCreatedAt()))
            .collect(Collectors.toList());
  }
}