package com.example.Messmate.Controller.Menu;

import com.example.Messmate.DTO.MenuDto;
import com.example.Messmate.DTO.UpdateMenuDTO;
import com.example.Messmate.Enum.DayEnum;
import com.example.Messmate.Enum.MealEnum;
import com.example.Messmate.Errors.ApiResponse;
import com.example.Messmate.Model.MenuModel;
import com.example.Messmate.ResponseDto.MenuresponseDTO;
import com.example.Messmate.Service.GetMenudetails;
import com.example.Messmate.Service.UpdateMenudetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    GetMenudetails getMenudetails ;
    @PostMapping("/getMenuDetails")
    public ApiResponse<MenuresponseDTO> getmenu(@RequestBody MenuDto menuDto ) {
        System.out.println("we are in the controller");
       return  getMenudetails.getmenudetails(menuDto) ;

    }

    @Autowired
    UpdateMenudetails updateMenudetails ;
    @PutMapping("/UpdateMenutext/{dayname}/{mealType}")
    public  MenuModel  updatedetails(@RequestBody UpdateMenuDTO updateMenuDTO , @PathVariable DayEnum dayname , @PathVariable MealEnum mealType)  {

        return   updateMenudetails.updateservice(updateMenuDTO , dayname , mealType ) ;

    }

}
