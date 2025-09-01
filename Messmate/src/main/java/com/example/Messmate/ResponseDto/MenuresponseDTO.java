package com.example.Messmate.ResponseDto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class MenuresponseDTO {

    private  String day ;
    private  String mealType ;
    private  String  text ;
    private LocalDateTime createdat ;
    private  LocalDateTime updatedat ;


}
