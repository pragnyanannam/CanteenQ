# CanteenQ – Spring Boot REST API

## About
CanteenQ is a canteen management application built using Java and Spring Boot. It provides REST APIs to manage products, inventory, and customer orders.

## Technologies Used
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Features
- Add new products
- View all products
- Search products by ID
- Create customer orders
- Automatically update product stock
- Retrieve order details
- Validate insufficient stock
- Handle missing products and orders
- Find low-stock products

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Add a product |
| GET | `/products` | View all products |
| GET | `/products/{id}` | Get product by ID |
| GET | `/products/low-stock?threshold=5` | Find low-stock products |
| POST | `/orders` | Create an order |
| GET | `/orders/{id}` | Get order by ID |

## Run the Application

```cmd
mvnw.cmd spring-boot:run
```

Application URL: http://localhost:8080

H2 Console: http://localhost:8080/h2-console

## Database Configuration
- Database: H2
- Database name: `canteenqdb`
- JDBC URL: `jdbc:h2:mem:canteenqdb`
- Username: `sa`
- Password: (blank)

## Testing
All major API endpoints were tested using cURL, including successful order creation, stock deduction, insufficient-stock validation, missing-product handling, and low-stock filtering.

## Project
CanteenQ – Week 3 Internship Task: Spring Boot REST API with H2.
