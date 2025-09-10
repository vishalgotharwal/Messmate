package com.example.Messmate.Service;


import com.example.Messmate.DTO.MealBookDto;
import com.example.Messmate.Errors.ApiResponse;
import com.example.Messmate.Model.MealBookModel;
import com.example.Messmate.Repository.MealBookingRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class MealBookingService {

    private HttpServletRequest getCurrentRequest() {
        return ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
    }




    @Autowired
    MealBookingRepository mealBookingRepository ;
    public ApiResponse<MealBookModel> mealbookservice(MealBookDto mealBookDto) {

        MealBookModel mealBookModel = new MealBookModel() ;

        HttpServletRequest request = getCurrentRequest() ;

        Long Userid = (Long) request.getAttribute("Userid");

        if(Userid == null){
            throw  new RuntimeException("Userid is Missing ") ;
        }
        else{
            System.out.println("UserID is  ::: " + Userid);
        }


        mealBookModel.setUserid(Userid);
        mealBookModel.setDate(LocalDate.now());
        mealBookModel.setMealtype(mealBookDto.getMealtype());
        //here a status field will be come after according to the messhead
        mealBookModel.setCreatedat(LocalDateTime.now());

      MealBookModel model =     mealBookingRepository.save(mealBookModel) ;

      if(model != null){
          return  new ApiResponse<MealBookModel>( true , model , "successfully update the meal " , 200) ;
      }
      else{
          return  new ApiResponse<MealBookModel>( true , model , "Please Try again" , 400) ;
      }

    }

}
