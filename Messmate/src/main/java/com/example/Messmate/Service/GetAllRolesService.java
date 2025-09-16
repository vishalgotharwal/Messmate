package com.example.Messmate.Service;


import com.example.Messmate.Model.RoleModel;
import com.example.Messmate.Repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllRolesService {

    @Autowired
    RoleRepository roleRepository ;
    public List<RoleModel> getRoles() {

         return roleRepository.findAll() ;

    }

}
