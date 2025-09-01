package com.example.Messmate.Service;


import com.example.Messmate.DTO.UpdateMenuDTO;
import com.example.Messmate.Enum.DayEnum;
import com.example.Messmate.Enum.MealEnum;
import com.example.Messmate.Model.MenuModel;
import com.example.Messmate.Repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UpdateMenudetails {

    @Autowired
    MenuRepository menuRepository ;

    public  MenuModel updateservice(UpdateMenuDTO updateMenuDTO , DayEnum  Dayname , MealEnum MealType ) {



   MenuModel menu =  menuRepository.findByDayAndMealType(Dayname , MealType)
           .orElseThrow(() -> new RuntimeException("text not found ")) ;

    String items =  menu.getItems() ;

        String text = updateMenuDTO.getText() ;

        menu.setItems(text);
        menu.setUpdatedat(LocalDateTime.now());
        return  menuRepository.save(menu) ;
    }

}
