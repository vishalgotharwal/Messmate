package com.example.Messmate.Service;


import com.example.Messmate.DTO.NotificationDTO;
import com.example.Messmate.Enum.ComplaintStatus;
import com.example.Messmate.Enum.StatusEnum;
import com.example.Messmate.Model.NotificationModel;
import com.example.Messmate.Repository.ComplaintNotificationRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Service
public class ComplaintNotificationService {

    @Autowired
    ComplaintNotificationRepository complaintNotificationRepository ;

    private HttpServletRequest getCurrentRequest() {
        return ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
    }
    public  String   compalaintNotification(NotificationDTO notificationDTO ) {

        NotificationModel notificationModel = new NotificationModel() ;

        HttpServletRequest request = getCurrentRequest() ;

        Long Userid = (Long) request.getAttribute("Userid");

        if(Userid == null){
            throw  new RuntimeException("Userid is Missing ") ;
        }
        else{
            System.out.println("UserID is  ::: " + Userid);
        }


        notificationModel.setUserid(Userid);
        notificationModel.setMessage(notificationDTO.getText());
        // please here set the complaint status after some time
        notificationModel.setCreatedat(LocalDateTime.now());
notificationModel.setStatus(ComplaintStatus.Pending);
        complaintNotificationRepository.save(notificationModel) ;

        return notificationDTO.getText() ;

    }

}
