# SmartKart – Online Shopping Website

SmartKart is an online shopping web application developed using Java, Spring Boot, MySQL, and Thymeleaf.

## Features

- User Registration and Login
- Secure Authentication using Spring Security
- Product Listing
- Shopping Cart Management
- Checkout System
- Order Placement
- My Orders
- User Account Management
- Admin Module

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- Thymeleaf
- HTML5
- CSS3
- JavaScript
- Maven
- IntelliJ IDEA

## Project Structure

```text
SmartKart/
├── src/
│   ├── main/
│   │   ├── java/com/smartkart/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── SecurityConfig.java
│   │   │   └── SmartKartApplication.java
│   │   └── resources/
│   │       └── templates/
│   └── test/
├── pom.xml
└── README.md
```

## Requirements

- Java JDK 25
- MySQL Server
- IntelliJ IDEA
- Maven

## Database Configuration

1. Create a MySQL database named `smartkart`.
2. Create your local `application.properties` file inside `src/main/resources/`.
3. Configure your own database username and password.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smartkart
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Important:** Never upload real database passwords or credentials to GitHub.

## How to Run

Clone the repository:

```bash
git clone https://github.com/avinash007kumars-prog/SmartKart.git
```

Open the project in IntelliJ IDEA and run:

```bash
.\mvnw.cmd spring-boot:run
```

Open your browser:

```text
http://localhost:8080
```

## Developer

**Avinash Kumar**

GitHub: https://github.com/avinash007kumars-prog

---

*SmartKart – Online Shopping Website | Java Spring Boot Project*
