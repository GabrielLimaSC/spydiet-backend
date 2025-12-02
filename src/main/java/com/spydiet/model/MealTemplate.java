package com.spydiet.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table( name = "meal_templates" )
public class MealTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "meal_template_id")
    private Long mealTemplateId;

    @ManyToOne
    @JoinColumn( name = "diet_plan_id", nullable = false )
    private DietPlan dietPlan;

    @Column(name = "meal_name", nullable = false)
    private String mealName;

    @Column( name = "protein_target_grams", precision = 10, scale = 2)
    private BigDecimal proteinTargetGrams;

    @Column( name = "carbs_target_grams", precision = 10, scale = 2)
    private BigDecimal carbsTargetGrams;

    @Column( name = "fats_target_grams", precision = 10, scale = 2)
    private BigDecimal fatsTargetGrams;

    @Column( name = "calories_target", precision = 10, scale = 2)
    private BigDecimal caloriesTarget;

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
