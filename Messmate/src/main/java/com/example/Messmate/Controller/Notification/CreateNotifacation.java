package com.example.Messmate.Controller.Notification;


import com.example.Messmate.DTO.NotificationDTO;
import com.example.Messmate.Service.ComplaintNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notification")
public class CreateNotifacation {

    @Autowired
    ComplaintNotificationService complaintNotificationService ;


     @PostMapping("/complaint")
    public  String getNotification(@RequestBody NotificationDTO notificationDTO) {

   return    complaintNotificationService.compalaintNotification(notificationDTO) ;

    }

}
