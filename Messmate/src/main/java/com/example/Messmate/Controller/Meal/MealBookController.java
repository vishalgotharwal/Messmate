package com.example.Messmate.Controller.Meal;


import com.example.Messmate.DTO.MealBookDto;
import com.example.Messmate.Errors.ApiResponse;
import com.example.Messmate.Model.MealBookModel;
import com.example.Messmate.Service.MealBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/meal/")
public class MealBookController {

@Autowired
    MealBookingService mealBookingService ;
    @PostMapping("/mealbook")
    public ApiResponse<MealBookModel>  mealbooking(@RequestBody MealBookDto mealBookDto) {

        return  mealBookingService.mealbookservice(mealBookDto );

    }

}
