package com.example.Messmate.Service;


import com.example.Messmate.DTO.UserloginDTO;
import com.example.Messmate.Errors.ApiResponse;
import com.example.Messmate.Jwt.JwtCreator;
import com.example.Messmate.Model.RoleModel;
import com.example.Messmate.Model.UsersModel;
import com.example.Messmate.Repository.RoleRepository;
import com.example.Messmate.Repository.UserloginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserloginService {

    @Autowired
    UserloginRepository userloginRepository ;
    @Autowired
    RoleRepository roleRepository ;
    @Autowired
    JwtCreator jwtCreator ;
    public ApiResponse<String> loginservice(UserloginDTO userloginDTO) {

      Optional<UsersModel>getuserdetails =  userloginRepository.findByEmail(userloginDTO.getEmail()) ;
      Long Userid = getuserdetails.get().getId()  ;

      if(Userid == null){
          throw new RuntimeException("userid is missing ") ;
      }

      if(getuserdetails.isEmpty()){
          return  new ApiResponse<>(false , null , "Email not found" , 400) ;
      }

      // now check the password

        String password = userloginDTO.getPassword() ;
        String actualPassword = getuserdetails.get().getPassword() ;
        Long roleid = getuserdetails.get().getRole().getId() ;

        if(roleid == null){
            throw new RuntimeException("Roleid not found") ;
        }
        Optional<RoleModel>getRoles =  roleRepository.findById(roleid) ;
  String RoleName =  getRoles.get().getRolename() ;
  if(RoleName == null){
      throw new RuntimeException("roleName not found") ;
  }
        System.out.println("password" + password + "and actual password " +actualPassword );
if(!password.equals(actualPassword ) ){
    throw  new RuntimeException("password does not match with the actual password ") ;
}

        // Generate JWT token
        String token = jwtCreator.generateToken( RoleName  , Userid );
if(token == null){
    throw new RuntimeException("Token generation failed");
}
        System.out.println("token generate");
        return new ApiResponse<>(true, token, "Successfully login", 200);
    }


    }


