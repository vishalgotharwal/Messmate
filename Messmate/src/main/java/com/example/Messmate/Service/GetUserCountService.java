package com.example.Messmate.Service;


import com.example.Messmate.Model.MealBookModel;
import com.example.Messmate.Model.UsersModel;
import com.example.Messmate.Repository.MealBookingRepository;
import com.example.Messmate.Repository.UserloginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GetUserCountService {


    @Autowired
    UserloginRepository userloginRepository ;
@Autowired
    MealBookingRepository mealBookingRepository ;


    public Integer UserCount() {
        UsersModel usersModel = new UsersModel() ;
        MealBookModel mealBookModel = new MealBookModel() ;

     return Math.toIntExact(userloginRepository.count() + mealBookingRepository.count());




    }


}
