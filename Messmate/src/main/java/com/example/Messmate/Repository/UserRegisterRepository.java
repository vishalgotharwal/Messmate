package com.example.Messmate.Repository;


import com.example.Messmate.Model.UsersModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRegisterRepository  extends JpaRepository<UsersModel , Long > {
}
