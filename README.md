# E-Commerce Backend API

A scalable and secure E-Commerce Backend REST API built using Java and Spring Boot.

## Features

- User Registration & Login
- JWT Authentication
- Role-Based Authorization
- Product Management
- Cart Management
- Order Management
- Redis Caching
- Swagger API Documentation
- Docker Support
- Global Exception Handling

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Security
- JWT
- Hibernate / JPA
- MySQL
- Redis
- Maven
- Docker
- Swagger / OpenAPI

---

## Project Structure

```bash
src
 ┣ main
 ┃ ┣ java
 ┃ ┃ ┣ controller
 ┃ ┃ ┣ service
 ┃ ┃ ┣ repository
 ┃ ┃ ┣ model
 ┃ ┃ ┣ dto
 ┃ ┃ ┣ security
 ┃ ┃ ┣ config
 ┃ ┃ ┗ exception
 ┃ ┗ resources
```

---

## API Modules

### Authentication APIs
- Register User
- Login User
- JWT Token Generation

### Product APIs
- Add Product
- Update Product
- Delete Product
- Get Products

### Cart APIs
- Add to Cart
- Remove from Cart
- View Cart

### Order APIs
- Place Order
- View Orders
- Order Management

---

## Security Features

- JWT-Based Authentication
- Password Encryption
- Role-Based Access Control
- Secure REST APIs

---

## Tools & Technologies Used

| Technology | Purpose |
|------------|---------|
| Spring Boot | Backend Framework |
| Spring Security | Authentication & Authorization |
| Hibernate/JPA | ORM |
| MySQL | Database |
| Redis | Caching |
| Docker | Containerization |
| Swagger | API Documentation |

---

## Running the Application

### Clone Repository

```bash
git clone https://github.com/chandanpani196-dot/ecommerce-backend-api.git
```

### Navigate to Project

```bash
cd ecommerce-backend-api
```

### Run Application

```bash
mvn spring-boot:run
```

---

## Swagger Documentation

After running the application:

```bash
http://localhost:8080/swagger-ui.html
```

---

## Docker Support

Build Docker Image:

```bash
docker build -t ecommerce-backend-api .
```

Run Docker Container:

```bash
docker run -p 8080:8080 ecommerce-backend-api
```

---

## Future Enhancements

- Payment Gateway Integration
- Email Notifications
- Microservices Architecture
- Kafka Integration
- CI/CD Pipeline
- Kubernetes Deployment

---

## Author

Chandan Pani

GitHub:
https://github.com/chandanpani196-dot
