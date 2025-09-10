package com.example.Messmate.Model;


import com.example.Messmate.Enum.MealEnum;
import com.example.Messmate.Enum.StatusEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "mealbooking")
public class MealBookModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private  Long id ;


    private  Long  userid   ;

    private LocalDate date ;
    @Enumerated(EnumType.STRING)
    private MealEnum mealtype ;
    @Enumerated(EnumType.STRING)
    private StatusEnum  status ;

    private LocalDateTime createdat ;
}
