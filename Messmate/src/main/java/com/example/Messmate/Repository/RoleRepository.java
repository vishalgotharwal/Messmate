package com.example.Messmate.Repository;

import com.example.Messmate.Model.RoleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository  extends JpaRepository<RoleModel , Long> {
}
