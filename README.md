#  FoodExpress - Backend (Spring Boot)

This is the robust REST API backend for the FoodExpress ordering system, built using Spring Boot, Spring Security, and MySQL. It follows a clean Layered Architecture (Controller, Service, Repository, Entity).

##  Tech Stack
- **Framework:** Spring Boot 3.x (Embedded Tomcat Server)
- **Language:** Java 17
- **Database:** MySQL
- **ORM:** Spring Data JPA
- **Security:** JWT (JSON Web Tokens) & BCrypt Password Encoding

---

##  Database Setup
The database schema and sample data are included directly within this repository.

1. Create a database named `food_express` in your MySQL Server.
2. Import the SQL script located at: `/db-script/food_express_db.sql`.
3. Update `src/main/resources/application.properties` with your local MySQL username and password.

---

## Challenges & Solutions (Bug Log)

### 1. JWT & Security Configuration
- **Challenge:** Encountered `403 Forbidden` errors when trying to access food list endpoints after implementing Spring Security.
- **Solution:** Configured `SecurityFilterChain` to permit all GET requests to the `/api/food` endpoint while protecting the order placement routes.

### 2. Cross-Origin Resource Sharing (CORS)
- **Challenge:** The React frontend (Port 3000) was unable to fetch data from the Spring Boot backend (Port 8080) due to CORS policy blocker.
- **Solution:** Added a Global CORS configuration using `@CrossOrigin` to allow seamless requests from the React development server.

### 3. Database Connectivity
- **Challenge:** Application failing to start due to `Communications link failure`.
- **Solution:** Fixed the `application.properties` file to ensure the JDBC URL and MySQL time zone settings were correct and matching the active local MySQL instance.

---

## 🚀 How to Run
1. Open the project in IntelliJ IDEA.
2. Ensure Maven dependencies are fully loaded.
3. Run `BackendApplication.java`.
