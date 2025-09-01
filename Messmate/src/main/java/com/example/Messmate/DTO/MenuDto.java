package com.example.Messmate.DTO;


import com.example.Messmate.Enum.DayEnum;
import com.example.Messmate.Enum.MealEnum;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuDto {
    private DayEnum day ;
    private MealEnum mealType ;
}
