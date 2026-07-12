# Spring Boot RestTemplate Microservices

A beginner-friendly and production-style Spring Boot Microservices project demonstrating inter-service communication using **RestTemplate**.

This project contains two independent microservices:

- **User Service** (Provider)
- **Order Service** (Consumer)

The Order Service consumes the REST API exposed by the User Service using Spring's `RestTemplate`.

---

## 📌 Project Objective

The purpose of this project is to understand how one microservice communicates with another using HTTP requests before moving to advanced communication mechanisms such as:

- Eureka Service Discovery
- Feign Client
- WebClient
- API Gateway

---

## 🏗 Project Architecture

```
                HTTP Request
                      │
                      ▼
            +------------------+
            |   Order Service  |
            |      (8082)      |
            +--------+---------+
                     |
                     | RestTemplate
                     |
                     ▼
            +------------------+
            |    User Service  |
            |      (8081)      |
            +------------------+
```

---

## 📂 Project Structure

```
RestTemplate
│
├── user-service
│   ├── controller
│   ├── service
│   ├── model
│   └── resources
│
└── order-service
    ├── controller
    ├── service
    ├── dto
    ├── config
    └── resources
```

---

## 🛠 Technologies Used

- Java 17
- Spring Boot
- Spring Web
- RestTemplate
- Maven
- Lombok
- REST API
- IntelliJ IDEA
- Postman

---

## 📦 Microservices

### User Service

**Port**

```
8081
```

Responsible for providing User information.

API

```
GET /users/{id}
```

Example

```
GET http://localhost:8081/users/101
```

Response

```json
{
    "id":101,
    "name":"Aditya",
    "city":"Bangalore"
}
```

---

### Order Service

**Port**

```
8082
```

Consumes the User Service API using RestTemplate.

API

```
GET /orders/user/{id}
```

Example

```
GET http://localhost:8082/orders/user/101
```

---

## ⚙ How RestTemplate Works

```java
User user = restTemplate.getForObject(
        "http://localhost:8081/users/" + id,
        User.class
);
```

Internally RestTemplate:

1. Creates an HTTP GET request.
2. Calls User Service.
3. Receives JSON response.
4. Converts JSON into a Java Object using Jackson.
5. Returns the User object.

---

## 🔄 Request Flow

```
Client
   │
   ▼
Order Controller
   │
   ▼
Order Service
   │
   ▼
RestTemplate
   │
   ▼
User Controller
   │
   ▼
User Service
   │
   ▼
User Object
   │
   ▼
JSON Response
   │
   ▼
RestTemplate
   │
   ▼
Order Service
   │
   ▼
Client
```

---

## ▶ Running the Project

### Step 1

Start User Service

Runs on

```
http://localhost:8081
```

---

### Step 2

Start Order Service

Runs on

```
http://localhost:8082
```

---

### Step 3

Test User Service

```
GET http://localhost:8081/users/101
```

---

### Step 4

Test Order Service

```
GET http://localhost:8082/orders/user/101
```

---

## Expected Output

```json
{
    "id":101,
    "name":"Aditya",
    "city":"Bangalore"
}
```

---

## 📖 Concepts Covered

- Spring Boot Fundamentals
- REST API Development
- Layered Architecture
- RestTemplate Configuration
- Dependency Injection
- @Bean
- @Autowired
- Controller Layer
- Service Layer
- DTO
- POJO
- JSON Serialization
- JSON Deserialization
- HTTP Communication
- GET API
- Microservices Communication
- Maven Project Structure

---

## 📚 Learning Outcomes

After completing this project you will understand:

- How microservices communicate over HTTP.
- How RestTemplate performs API calls.
- Difference between Model, DTO and Entity.
- How JSON is converted into Java Objects.
- Creating reusable RestTemplate beans.
- Layered architecture in Spring Boot.
- Basic microservices communication.

---

## 🚀 Future Enhancements

- ResponseEntity
- POST API
- PUT API
- DELETE API
- exchange()
- HttpHeaders
- HttpEntity
- Exception Handling
- Validation
- MySQL Integration
- JPA & Hibernate
- Eureka Server
- @LoadBalanced RestTemplate
- Spring Cloud Config
- API Gateway
- OpenFeign
- WebClient
- Docker
- Zipkin
- Spring Boot Admin
- Kubernetes Deployment

---

## 👨‍💻 Author

**Aditya Pandey**

Java Full Stack Developer
