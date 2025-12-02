package com.spydiet.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table( name = "foods" )
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "food_id")
    private Long foodId;

    @Column( name = "food_name", nullable = false)
    private String foodName;

    @Column( name = "food_protein_per_100g", precision = 10, scale = 2 )
    private BigDecimal foodProteinPer100g;

    @Column( name = "food_carbs_per_100g", precision = 10, scale = 2 )
    private BigDecimal foodCarbsPer100g;

    @Column( name = "food_fats_per_100g", precision = 10, scale = 2 )
    private BigDecimal foodFatsPer100g;

    @Column( name = "food_calories_per_100g", precision = 10, scale = 2 )
    private BigDecimal foodCaloriesPer100g;

    @Column( name = "created_at", updatable = false )
    private LocalDateTime createdAt;

    @Column( name = "updated_at" )
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }


}
