package com.example.Messmate.Repository;

import com.example.Messmate.DTO.UserloginDTO;
import com.example.Messmate.Model.UsersModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;

@Repository
public interface UserloginRepository extends JpaRepository<UsersModel, Long> {

    Optional<UsersModel>findByEmail(String email) ;
}
