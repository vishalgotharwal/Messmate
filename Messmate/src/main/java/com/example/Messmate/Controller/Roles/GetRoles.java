package com.example.Messmate.Controller.Roles;


import com.example.Messmate.Errors.ApiResponse;
import com.example.Messmate.Model.RoleModel;
import com.example.Messmate.Service.GetAllRolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authorization.method.AuthorizeReturnObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class GetRoles {

    @Autowired
    GetAllRolesService getAllRolesService ;
    @GetMapping("/getallroles")
    public List<RoleModel> Roles() {
       return   getAllRolesService.getRoles() ;
    }
}
