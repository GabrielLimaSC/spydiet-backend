package com.spydiet.repository;

import com.spydiet.model.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Usuarios por nome
    List<User> findByUserName(String userName);

        /*  Java Persistence Query Language
            @Query(SELECT * FROM users WHERE user_name = ?)
            List<User> findByUserNameIgnoreCase(@Param("userName") String userName); */

    // Usuario por email
    Optional<User> findByUserEmail(String userEmail);

    // Verificando se email ja existe
    boolean existsByUserEmail(String userEmail);

}
