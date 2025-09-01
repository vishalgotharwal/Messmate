package com.example.Messmate.Service;

import com.example.Messmate.DTO.MenuDto;
import com.example.Messmate.Enum.DayEnum;
import com.example.Messmate.Enum.MealEnum;
import com.example.Messmate.Errors.ApiResponse;
import com.example.Messmate.Model.MenuModel;
import com.example.Messmate.Repository.MenuRepository;
import com.example.Messmate.ResponseDto.MenuresponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GetMenudetails {

    @Autowired
    MenuRepository menuRepository ;
    public ApiResponse<MenuresponseDTO>getmenudetails(MenuDto menuDto)


    {


        System.out.println("Incoming Day: " + menuDto.getDay());
        System.out.println("Incoming Meal: " + menuDto.getMealType());

DayEnum day = menuDto.getDay() ;
MealEnum meal = menuDto.getMealType() ;

        System.out.println("day : " + day + "and : " + meal + " meal");
        MenuModel menu = menuRepository.findByDayAndMealType(day , meal )
                .orElseThrow(() -> new RuntimeException("Menu not found for given day & meal type"));


        MenuresponseDTO menuresponseDTO  =new MenuresponseDTO() ;

        menuresponseDTO.setDay(String.valueOf(menu.getDay()));
        menuresponseDTO.setMealType(menu.getMealType().toString());
        menuresponseDTO.setText(menu.getItems());
        menuresponseDTO.setCreatedat(menu.getCreatedat());
        menuresponseDTO.setUpdatedat(menu.getUpdatedat());

        return new ApiResponse<>(true,   menuresponseDTO,"Menu fetched successfully", 200);
    }

    }

