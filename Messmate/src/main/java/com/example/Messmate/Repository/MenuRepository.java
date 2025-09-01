package com.example.Messmate.Repository;


import com.example.Messmate.Enum.DayEnum;
import com.example.Messmate.Enum.MealEnum;
import com.example.Messmate.Model.MenuModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MenuRepository extends JpaRepository<MenuModel , Long > {

    Optional<MenuModel> findByDayAndMealType(DayEnum  day, MealEnum  mealType);

}
