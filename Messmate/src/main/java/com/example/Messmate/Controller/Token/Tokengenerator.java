package com.example.Messmate.Controller.Token;


import com.example.Messmate.DTO.MealBookDto;
import com.example.Messmate.Service.GenerateTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/token")
public class Tokengenerator {

    @Autowired
    GenerateTokenService generateTokenService ;
    @PostMapping("/generate")
    public String   generateToken(@RequestBody MealBookDto mealBookDto) {

  String token=  generateTokenService.genateToken(
        mealBookDto
) ;

      return   token ;

    }

}
