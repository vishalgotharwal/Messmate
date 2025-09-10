package com.example.Messmate.DTO;


import com.example.Messmate.Enum.MealEnum;
import com.example.Messmate.Enum.StatusEnum;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.service.annotation.GetExchange;

import java.time.LocalDate;

@Getter
@Setter
public class MealBookDto {

    private MealEnum mealtype ;
}
