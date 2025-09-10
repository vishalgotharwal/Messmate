package com.example.Messmate.Service;


import com.example.Messmate.DTO.MealBookDto;
import com.example.Messmate.Model.TokenModel;
import com.example.Messmate.Repository.TokengenerateRepository;
import com.example.Messmate.Utils.PasswordGenerator;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Service
public class GenerateTokenService {


    private HttpServletRequest getCurrentRequest() {
        return ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
    }

    @Autowired
    TokengenerateRepository tokengenerateRepository ;

    public String  genateToken(MealBookDto mealBookDto) {


        TokenModel tokenModel = new TokenModel() ;

         String  Tokencode =  PasswordGenerator.GeneratePassword() ;

        HttpServletRequest request = getCurrentRequest() ;

        Long Userid = (Long) request.getAttribute("Userid");

        if(Userid == null){
            throw  new RuntimeException("Userid is Missing ") ;
        }
        else{
            System.out.println("UserID is  ::: " + Userid);
        }


        tokenModel.setUserid(Userid);
        tokenModel.setTokencode(Tokencode);
        tokenModel.setValidfrom(LocalDateTime.now());
        tokenModel.setValidto(LocalDateTime.now().plusHours(1));
      tokenModel.setMealtype(mealBookDto.getMealtype());


      tokengenerateRepository.save(tokenModel) ;

      return  Tokencode ;




    }


}
