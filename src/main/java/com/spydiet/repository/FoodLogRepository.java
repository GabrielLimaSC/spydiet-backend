package com.spydiet.repository;

import com.spydiet.model.FoodLog;
import com.spydiet.model.MealTemplate;
import com.spydiet.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FoodLogRepository extends JpaRepository<FoodLog, Long> {

    // Buscar todos os logs de um usuario
    List<FoodLog> findByUser(User user);

    // Buscar todos os logs de uma refeição específica
    List<FoodLog> findByMealTemplate(MealTemplate mealTemplate);

    // Calcular total de proteína consumida em um período
    @Query("SELECT SUM(f.calculatedProtein) FROM FoodLog f " +
            "WHERE f.user = :user " +
            "AND f.dateAndHour BETWEEN :start AND :end")
    BigDecimal calcularProteinaDoDia(
            @Param("user") User user,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}