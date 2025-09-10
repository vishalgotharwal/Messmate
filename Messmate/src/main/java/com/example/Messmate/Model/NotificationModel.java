package com.example.Messmate.Model;


import com.example.Messmate.Enum.ComplaintStatus;
import com.example.Messmate.Enum.StatusEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "complaint")
public class NotificationModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private  Long id ;

    private  Long userid ;

    private  String message ;

    @Enumerated(EnumType.STRING)
    private ComplaintStatus status ;

    private LocalDateTime createdat ;

}
