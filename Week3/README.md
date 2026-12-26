# Week 3 – CanteenQ Spring Boot REST API

## Project Overview
CanteenQ is a Spring Boot REST API for managing canteen products, stock, and customer orders.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven

## Features
- Add and view products
- Search products by ID
- Check low-stock products
- Place customer orders
- Automatically update product stock
- Validate orders and available stock
- Handle errors with appropriate HTTP responses

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Add a product |
| GET | `/products` | View all products |
| GET | `/products/{id}` | Get product by ID |
| GET | `/products/low-stock?threshold=5` | Find low-stock products |
| POST | `/orders` | Place an order |
| GET | `/orders/{id}` | View an order |

## Run the Project

```bash
mvnw.cmd spring-boot:run
```

The application runs at `http://localhost:8080`.

## H2 Database Console

Open `http://localhost:8080/h2-console`.

JDBC URL: `jdbc:h2:mem:canteenqdb`  
Username: `sa`  
Password: Leave blank

## Internship Task
SkillMe Java Internship – Week 3: Spring Boot REST API with H2.
