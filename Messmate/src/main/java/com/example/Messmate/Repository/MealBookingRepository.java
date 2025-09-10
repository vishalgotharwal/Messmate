package com.example.Messmate.Repository;


import com.example.Messmate.Model.MealBookModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MealBookingRepository extends JpaRepository<MealBookModel , Long > {
}
