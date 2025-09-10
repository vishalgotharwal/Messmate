package com.example.Messmate.Repository;

import com.example.Messmate.Model.NotificationModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplaintNotificationRepository extends JpaRepository<NotificationModel , Long> {
}
