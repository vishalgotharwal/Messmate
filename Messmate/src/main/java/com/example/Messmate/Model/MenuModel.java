package com.example.Messmate.Model;

import com.example.Messmate.Enum.DayEnum;
import com.example.Messmate.Enum.MealEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name =  "menu")
public class MenuModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private  Long id ;

@Column(name = "day_enum")
@Enumerated(EnumType.STRING)
    private DayEnum day ;

    @Column(name = "meal_enum")
    @Enumerated(EnumType.STRING)
    private MealEnum mealType;

    @Column(name = "items")
    private  String  items ;
    @Column(name = "createdat")
    private LocalDateTime createdat ;
    @Column(name = "updatedat")
    private  LocalDateTime updatedat ;
    @Column(name = "createdby")
    private  Long createdby ;


}
