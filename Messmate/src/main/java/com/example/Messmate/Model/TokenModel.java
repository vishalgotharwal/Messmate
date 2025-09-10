package com.example.Messmate.Model;


import com.example.Messmate.Enum.MealEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "tokens")
@Getter
@Setter
public class TokenModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private  Long id ;

    @Column(name = "userid")
    private  Long userid ;
    @Column(name = "tokencode")
    private  String tokencode  ;

    @Column(name = "validfrom")
    private LocalDateTime validfrom ;

    @Column(name = "validto")
    private  LocalDateTime validto ;

    @Enumerated(EnumType.STRING)
    private MealEnum  mealtype ;

}
