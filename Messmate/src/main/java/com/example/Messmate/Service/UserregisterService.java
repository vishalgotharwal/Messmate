package com.example.Messmate.Service;


import com.example.Messmate.DTO.UserregsiterDTO;
import com.example.Messmate.Errors.ApiResponse;
import com.example.Messmate.Model.RoleModel;
import com.example.Messmate.Model.UsersModel;
import com.example.Messmate.Repository.RoleRepository;
import com.example.Messmate.Repository.UserRegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserregisterService {

    @Autowired UserRegisterRepository userRegisterRepository ;
    @Autowired RoleRepository roleRepository ;
    public UserregsiterDTO saveUser(UserregsiterDTO userregsiterDTO) {

        UsersModel user = new UsersModel();
        RoleModel role = roleRepository.findById(userregsiterDTO.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role Not Found during user register"));


   user.setName(userregsiterDTO.getName());
   user.setEmail(userregsiterDTO.getEmail());
   user.setPassword(userregsiterDTO.getPassword());

   if(role == null){
       throw new RuntimeException("Role Not Found") ;
   }
   user.setRole(role);


   user.setCreatedAt(LocalDateTime.now());
userRegisterRepository.save(user) ;

   UserregsiterDTO dto = new UserregsiterDTO() ;
  dto.setEmail(user.getEmail());
  dto.setName(user.getName());
  dto.setPassword(user.getPassword());
  dto.setRoleId(user.getRole().getId());


return  dto ;

    }

}
