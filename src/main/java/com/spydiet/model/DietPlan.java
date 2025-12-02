package com.spydiet.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table( name = "diet_plans" )
public class DietPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "diet_plan_id")
    private Long dietPlanId;

    // CHAVE ESTRANGEIRA (USER_ID)
    @ManyToOne
    @JoinColumn( name = "user_id", nullable = false )
    private User user;

    @Column( name = "plan_name", nullable = false )
    private String planName;

    @Column( name = "protein_target_grams", precision = 10, scale = 2)
    private BigDecimal proteinTargetGrams;

    @Column( name = "carbs_target_grams", precision = 10, scale = 2)
    private BigDecimal carbsTargetGrams;

    @Column( name = "fats_target_grams", precision = 10, scale = 2 )
    private BigDecimal fatsTargetGrams;

    @Column( name = "calories_target", precision = 10, scale = 2 )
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

    // Antes de atualizar o banco
    @PreUpdate
    protected void  onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}