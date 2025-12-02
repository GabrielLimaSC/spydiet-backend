package com.spydiet.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@Entity
@Table( name = "users" )
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column( name = "user_id" )
    private Long userId;

    @Column( name = "user_name", nullable = false )
    private String userName;

    @Column( name = "user_email", nullable = false, unique = true )
    private String userEmail;

    @Column( name = "user_weight" )
    private Integer userWeight;

    @Column( name = "user_height" )
    private Integer userHeight;

    @Column( name = "user_goal" )
    private String userGoal;

    @Column( name = "created_at", updatable = false )
    private LocalDateTime createdAt;

    @Column( name = "updated_at" )
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    // Antes de autalizar o banco
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}


/*
ENCAPSULAMENTO

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column( name = "user_id" )
private Long userId;

@Column( name = "user_name", nullable = false )
private String userName;

@PrePersist
protected void onCreate() {
createdAt = LocalDateTime.now();
updatedAt = LocalDateTime.now();
}



 */
