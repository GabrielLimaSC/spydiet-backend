# 🍽️ SpyDiet - Backend

Backend do aplicativo SpyDiet para controle de dieta e registro de macronutrientes.

## 📋 Sobre o Projeto

O SpyDiet permite que usuários:
- Criem planos de dieta personalizados com metas de macros
- Definam refeições (templates) para cada plano
- Cadastrem alimentos com informações nutricionais
- Registrem o consumo diário de alimentos
- Acompanhem automaticamente o progresso das metas

## 🛠️ Tecnologias

- **Java 25** (OpenJDK 25.0.1)
- **Spring Boot 3.x**
- **Spring Data JPA**
- **PostgreSQL 16**
- **Lombok**
- **Maven**

## 📦 Modelo de Dados

### Entidades

- **User**: Usuários do sistema
- **DietPlan**: Planos de dieta com metas de macronutrientes
- **MealTemplate**: Templates de refeições (café, almoço, jantar, etc.)
- **Food**: Alimentos com informações nutricionais por 100g
- **FoodLog**: Registros de consumo de alimentos

### Relacionamentos

- User 1:N DietPlan
- DietPlan 1:N MealTemplate
- MealTemplate 1:N FoodLog
- Food 1:N FoodLog
- User 1:N FoodLog

## 🚀 Como Executar

### Pré-requisitos

- Java 25
- PostgreSQL 16
- Maven

### Configuração

1. Clone o repositório
```bash
git clone https://github.com/seu-usuario/spydiet-backend.git
cd spydiet-backend
```

2. Configure o banco de dados no `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/spydiet_db
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

3. Execute a aplicação:
```bash
mvn spring-boot:run
```

A aplicação estará rodando em `http://localhost:8080`

## 📁 Estrutura do Projeto
```
src/main/java/com/spydiet/
├── config/          # Configurações 
├── model/           # Entidades JPA
├── repository/      # Repositories Spring Data JPA
├── service/         # Lógica de negócio 
└── controller/      # Endpoints REST 
```


## 📝 Licença

Este projeto está sob a licença MIT.

## 👨‍💻 Autor

[Lima](https://github.com/GabrielLimaSC)
