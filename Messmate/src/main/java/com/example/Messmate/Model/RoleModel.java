package com.example.Messmate.Model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "Roles")
public class RoleModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private  Long id ;

    @Column(name = "rolename")
    private  String rolename ;

    @JsonIgnore
    @OneToMany(mappedBy = "role")
    private List<UsersModel> usersModelList ;
}
