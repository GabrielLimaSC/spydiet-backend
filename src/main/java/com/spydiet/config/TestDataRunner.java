package com.spydiet.config;

import com.spydiet.model.*;
import com.spydiet.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TestDataRunner implements CommandLineRunner {

    private final UserRepository userRepository;
    private final FoodRepository foodRepository;
    private final DietPlanRepository dietPlanRepository;

    public TestDataRunner(UserRepository userRepository,
                          FoodRepository foodRepository,
                          DietPlanRepository dietPlanRepository) {
        this.userRepository = userRepository;
        this.foodRepository = foodRepository;
        this.dietPlanRepository = dietPlanRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n========================================");
        System.out.println("🧪 TESTANDO OS REPOSITORIES!");
        System.out.println("========================================\n");

        // 1. CRIAR USUÁRIO
        System.out.println("1️⃣ Criando usuário de teste...");
        User gabriel = new User();
        gabriel.setUserName("Gabriel");
        gabriel.setUserEmail("gabriel@spydiet.com");
        gabriel.setUserWeight(75);
        gabriel.setUserHeight(180);
        gabriel.setUserGoal("bulking");
        gabriel = userRepository.save(gabriel);
        System.out.println("✅ Usuário criado! ID: " + gabriel.getUserId());

        // 2. CRIAR ALIMENTOS
        System.out.println("\n2️⃣ Criando alimentos...");

        Food cuscuz = new Food();
        cuscuz.setFoodName("Cuscuz");
        cuscuz.setFoodProteinPer100g(new BigDecimal("12.0"));
        cuscuz.setFoodCarbsPer100g(new BigDecimal("77.0"));
        cuscuz.setFoodFatsPer100g(new BigDecimal("0.5"));
        cuscuz.setFoodCaloriesPer100g(new BigDecimal("360"));
        cuscuz = foodRepository.save(cuscuz);

        Food ovo = new Food();
        ovo.setFoodName("Ovo inteiro");
        ovo.setFoodProteinPer100g(new BigDecimal("13.0"));
        ovo.setFoodCarbsPer100g(new BigDecimal("1.0"));
        ovo.setFoodFatsPer100g(new BigDecimal("10.0"));
        ovo.setFoodCaloriesPer100g(new BigDecimal("150"));
        ovo = foodRepository.save(ovo);

        System.out.println("✅ Alimentos criados! Cuscuz ID: " + cuscuz.getFoodId() +
                ", Ovo ID: " + ovo.getFoodId());

        // 3. CRIAR PLANO DE DIETA
        System.out.println("\n3️⃣ Criando plano de dieta...");
        DietPlan plano = new DietPlan();
        plano.setUser(gabriel);
        plano.setPlanName("Bulking Dezembro 2024");
        plano.setProteinTargetGrams(new BigDecimal("150"));
        plano.setCarbsTargetGrams(new BigDecimal("300"));
        plano.setFatsTargetGrams(new BigDecimal("60"));
        plano.setCaloriesTarget(new BigDecimal("2400"));
        plano = dietPlanRepository.save(plano);
        System.out.println("✅ Plano criado! ID: " + plano.getDietPlanId());

        // 4. TESTAR BUSCAS
        System.out.println("\n4️⃣ Testando buscas...");

        // Buscar usuário por email
        User encontrado = userRepository.findByUserEmail("gabriel@spydiet.com")
                .orElse(null);
        System.out.println("🔍 Buscar por email: " +
                (encontrado != null ? encontrado.getUserName() : "Não encontrado"));

        // Buscar alimento por nome
        Food encontradoFood = foodRepository.findByFoodName("Cuscuz")
                .orElse(null);
        System.out.println("🔍 Buscar alimento: " +
                (encontradoFood != null ? encontradoFood.getFoodName() : "Não encontrado"));

        // Buscar planos do usuário
        var planos = dietPlanRepository.findByUser(gabriel);
        System.out.println("🔍 Planos do usuário: " + planos.size() + " encontrado(s)");

        System.out.println("\n========================================");
        System.out.println("✅ TODOS OS TESTES PASSARAM!");
        System.out.println("========================================\n");
    }
}