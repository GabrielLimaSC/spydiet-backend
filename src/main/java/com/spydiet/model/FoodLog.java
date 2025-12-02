package com.spydiet.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table( name = "food_logs" )
public class FoodLog {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    @Column(name = "food_log_id")
    private Long foodLogId;

    @ManyToOne
    @JoinColumn( name = "user_id", nullable = false )
    private User user;

    @ManyToOne
    @JoinColumn( name = "diet_plan_id", nullable = false )
    private DietPlan dietPlan;

    @ManyToOne
    @JoinColumn( name = "meal_template_id", nullable = false )
    private MealTemplate mealTemplate;

    @ManyToOne
    @JoinColumn( name = "food_id", nullable = false )
    private Food food;

    @Column( name = "food_grams", precision = 10, scale = 2)
    private BigDecimal foodGrams;

    @Column( name = "date_and_hour", nullable = false )
    private LocalDateTime dateAndHour;

    @Column( name = "calculated_protein", precision = 10, scale = 2)
    private BigDecimal calculatedProtein;

    @Column( name = "calculated_carbs", precision = 10, scale = 2)
    private BigDecimal calculatedCarbs;

    @Column( name = "calculated_fats", precision = 10, scale = 2)
    private BigDecimal calculatedFats;

    @Column( name = "calculated_calories", precision = 10, scale = 2)
    private BigDecimal calculatedCalories;

    @Column( name = "created_at", updatable = false )
    private LocalDateTime createdAt;

    @Column( name = "updated_at" )
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
