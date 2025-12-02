package com.spydiet.repository;

import com.spydiet.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FoodRepository extends JpaRepository<Food, Long> {

    // Buscar alimento por nome exato
    Optional<Food> findByFoodName(String foodName);

    // Buscar alimentos que contêm parte do nome
    List<Food> findByFoodNameContaining(String part);
}