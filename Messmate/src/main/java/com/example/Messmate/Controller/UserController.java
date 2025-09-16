package com.example.Messmate.Controller;
import com.example.Messmate.DTO.UserloginDTO;
import com.example.Messmate.DTO.UserregsiterDTO;
import com.example.Messmate.Errors.ApiResponse;
import com.example.Messmate.Model.UsersModel;
import com.example.Messmate.Service.UserloginService;
import com.example.Messmate.Service.UserregisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired UserregisterService userregisterService ;
    @PostMapping("/register")
    public ApiResponse<UserregsiterDTO> userregister (@RequestBody UserregsiterDTO userregsiterDTO) {

        UserregsiterDTO dto =   userregisterService.saveUser(userregsiterDTO) ;
        if(dto != null){
            return  new ApiResponse<UserregsiterDTO>(true , dto , "successfully save the user" , 200) ;
        }
else
            return  new ApiResponse<>(false , null , "Please Try again" , 400) ;
    }

    @Autowired
    UserloginService userloginService ;
    @PostMapping("/login")
    public ApiResponse<String>  login(@RequestBody UserloginDTO userloginDTO) {
        return  userloginService.loginservice(userloginDTO) ;
    }



}
