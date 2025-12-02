package com.spydiet.repository;

import com.spydiet.model.DietPlan;
import com.spydiet.model.MealTemplate;
import com.spydiet.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DietPlanRepository extends JpaRepository<DietPlan, Long> {

    // Buscar dietas de usuario
    List<DietPlan> findByUser(User user);

    // Buscar dietas por nome
    List<DietPlan> findByPlanName(String mealName);

    // Buscar dieta especifica de um usuario
    Optional<DietPlan> findByUserAndPlanName(User user, String planName);

}
