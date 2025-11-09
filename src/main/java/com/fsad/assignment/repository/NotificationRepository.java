package com.fsad.assignment.repository;
import com.fsad.assignment.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface NotificationRepository extends JpaRepository<Notification, Long> {
  List<Notification> findByReadFlagFalse();
}