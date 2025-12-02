package com.spydiet.repository;

import com.spydiet.model.DietPlan;
import com.spydiet.model.MealTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MealTemplateRepository extends JpaRepository<MealTemplate, Long> {

    // Buscar todas as refeições de uma dieta
    List<MealTemplate> findByDietPlan(DietPlan dietPlan);

    // Buscar refeição por nome (de qualquer plano)
    List<MealTemplate> findByMealName(String mealName);

    // Buscar refeição específica de um plano
    Optional<MealTemplate> findByDietPlanAndMealName(DietPlan dietPlan, String mealName);
}