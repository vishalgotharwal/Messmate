package com.example.Messmate.Model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "users")
public class UsersModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private  Long id ;
    private  String name ;
    private  String email ;
    private  String  password ;

    @ManyToOne
    @JoinColumn(name = "roleid", referencedColumnName = "id")
    private  RoleModel role ;
    @Column(name = "createdat")
    private LocalDateTime createdAt ;


}
