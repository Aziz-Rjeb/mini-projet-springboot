# 🏛️ FitTrack Pro - Architecture Overview

## 📐 System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLIENT (Postman/Browser)                 │
└────────────────────────────┬────────────────────────────────────┘
                             │ HTTP Requests
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                    API GATEWAY (Port 8080)                       │
│                   • JWT Validation                               │
│                   • Request Routing                              │
│                   • Load Balancing                               │
└─────────┬───────────────────┬───────────────┬────────────────────┘
          │                   │               │
          ▼                   ▼               ▼
┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐
│  AUTH SERVICE   │  │ WORKOUT SERVICE │  │ METRICS SERVICE │
│   (Port 8081)   │  │   (Port 8082)   │  │   (Port 8083)   │
│                 │  │                 │  │                 │
│ • Register      │  │ • Exercises     │  │ • Weight        │
│ • Login         │  │ • Workouts      │  │ • Measurements  │
│ • JWT Generate  │  │ • Sets/Reps     │  │ • Daily Metrics │
└────────┬────────┘  └────────┬────────┘  └────────┬────────┘
         │                    │                     │
         ▼                    ▼                     ▼
    ┌────────┐          ┌────────┐           ┌────────┐
    │auth-db │          │workout │           │metrics │
    │  5435  │          │  5436  │           │  5437  │
    └────────┘          └────────┘           └────────┘
                             │                     │
                             │ Kafka Events        │
                             ▼                     ▼
                    ┌─────────────────────────────────┐
                    │     APACHE KAFKA (9092)          │
                    │  Topics:                         │
                    │  • workout-completed             │
                    │  • weight-logged                 │
                    │  • personal-record-achieved      │
                    └──────────────┬───────────────────┘
                                   │ Subscribe
                                   ▼
                    ┌─────────────────────────────────┐
                    │    GOAL SERVICE (Port 8084)     │
                    │                                 │
                    │ • Fitness Goals                 │
                    │ • Progress Reports              │
                    │ • Weekly/Monthly Summaries      │
                    │                                 │
                    │ Feign Clients:                  │
                    │  → Workout Service              │
                    │  → Body Metrics Service         │
                    │                                 │
                    │ Circuit Breaker: Resilience4j   │
                    └──────────────┬──────────────────┘
                                   ▼
                              ┌────────┐
                              │goal-db │
                              │  5438  │
                              └────────┘

┌─────────────────────────────────────────────────────────────────┐
│              SERVICE DISCOVERY (Eureka - Port 8761)             │
│         All services register here for discovery                │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│         CONFIG SERVER (Port 8888) - Centralized Config          │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🔄 Communication Patterns

### 1. Synchronous Communication (Feign Client)

```
Goal Service ──Feign──> Workout Service
              (GET /api/workouts/{userId})
              
Goal Service ──Feign──> Body Metrics Service
              (GET /api/metrics/{userId}/latest)
```

**Use Case:** Real-time data retrieval for progress reports

**Features:**
- Circuit breaker fallback
- Load balancing via Eureka
- Timeout handling
- Automatic retries

---

### 2. Asynchronous Communication (Kafka)

```
Workout Service ──publish──> workout-completed ──consume──> Goal Service
                                                         └──> Body Metrics

Workout Service ──publish──> personal-record-achieved ──> Goal Service

Body Metrics ──publish──> weight-logged ──> Goal Service
```

**Use Case:** Event-driven updates and analytics

**Benefits:**
- Decoupled services
- Eventual consistency
- Scalable event processing
- Audit trail

---

## 🏗️ Project Structure

```
mini-projet-spring/
│
├── 📂 backend/                           # All microservices
│   │
│   ├── 📦 eureka-server/                 # Service Discovery
│   │   ├── src/main/java/...
│   │   ├── Dockerfile
│   │   └── pom.xml
│   │
│   ├── 📦 config-server/                 # Configuration
│   │   ├── src/main/java/...
│   │   ├── Dockerfile
│   │   └── pom.xml
│   │
│   ├── 📦 api-gateway/                   # API Gateway + JWT
│   │   ├── src/main/java/
│   │   │   └── com/fittrack/gateway/
│   │   │       ├── filter/AuthenticationFilter.java
│   │   │       └── config/JwtUtil.java
│   │   ├── Dockerfile
│   │   └── pom.xml
│   │
│   ├── 📦 auth-service/                  # Authentication
│   │   ├── src/main/java/
│   │   │   └── com/fittrack/auth/
│   │   │       ├── entity/User.java
│   │   │       ├── service/AuthService.java
│   │   │       └── controller/AuthController.java
│   │   ├── Dockerfile
│   │   └── pom.xml
│   │
│   ├── 📦 workout-service/               # Workouts
│   │   ├── src/main/java/
│   │   │   └── com/fittrack/workout/
│   │   │       ├── entity/
│   │   │       │   ├── Exercise.java
│   │   │       │   ├── WorkoutSession.java
│   │   │       │   └── ExerciseSet.java
│   │   │       ├── event/WorkoutEventPublisher.java
│   │   │       └── controller/
│   │   ├── Dockerfile
│   │   └── pom.xml
│   │
│   ├── 📦 body-metrics-service/          # Body Metrics
│   │   ├── src/main/java/
│   │   │   └── com/fittrack/metrics/
│   │   │       ├── entity/
│   │   │       │   ├── WeightEntry.java
│   │   │       │   └── BodyMeasurement.java
│   │   │       ├── event/MetricsEventListener.java
│   │   │       └── controller/
│   │   ├── Dockerfile
│   │   └── pom.xml
│   │
│   └── 📦 goal-service/                  # Goals & Progress
│       ├── src/main/java/
│       │   └── com/fittrack/goal/
│       │       ├── entity/
│       │       │   ├── FitnessGoal.java
│       │       │   └── WeeklySummary.java
│       │       ├── client/               # Feign Clients
│       │       │   ├── WorkoutServiceClient.java
│       │       │   └── MetricsServiceClient.java
│       │       ├── event/GoalEventListener.java
│       │       └── controller/GoalController.java
│       ├── Dockerfile
│       └── pom.xml
│
├── docker-compose.yml                    # Orchestration
├── SIMPLE-START.sh                       # ⭐ Start script
└── Documentation...
```

---

## 🔐 Security Flow

```
1. User registers/logs in
   ↓
2. Auth Service validates credentials
   ↓
3. JWT token generated (24h expiry)
   ↓
4. Client includes token in requests
   ↓
5. API Gateway validates JWT
   ↓
6. Request forwarded to service
   ↓
7. Service processes request
```

**Security Features:**
- BCrypt password encryption
- JWT-based authentication
- Role-based authorization (USER, ADMIN)
- API Gateway filters all requests
- Secure inter-service communication

---

## 📊 Data Flow Example

### User Creates Workout

```
1. POST /api/workouts (via API Gateway)
   ↓
2. JWT validation in API Gateway
   ↓
3. Route to Workout Service
   ↓
4. Save to workout-db
   ↓
5. Publish "workout-completed" event to Kafka
   ↓
6. Goal Service consumes event
   ↓
7. Update WeeklySummary/MonthlySummary
   ↓
8. Body Metrics Service consumes event
   ↓
9. Update DailyMetrics
```

### User Requests Progress Report

```
1. GET /api/goals/progress-report/{userId}
   ↓
2. JWT validation in API Gateway
   ↓
3. Route to Goal Service
   ↓
4. Goal Service uses Feign Client
   ├── Call Workout Service → get latest workouts
   └── Call Body Metrics → get latest weight
   ↓
5. Aggregate data from multiple sources
   ↓
6. Return comprehensive progress report
   
   (If service fails → Circuit Breaker → Fallback)
```

---

## 🎯 Technology Stack

### Core Framework
- **Spring Boot 3.2.1** - Application framework
- **Spring Cloud 2023.0.0** - Microservices tools

### Communication
- **Spring Cloud Gateway** - API Gateway
- **OpenFeign** - Declarative REST client
- **Apache Kafka** - Event streaming

### Service Discovery
- **Netflix Eureka** - Service registry

### Data
- **Spring Data JPA** - ORM
- **PostgreSQL 15** - Database (4 instances)

### Security
- **Spring Security** - Authentication framework
- **JJWT 0.12.3** - JWT tokens

### Resilience
- **Resilience4j** - Circuit breaker, rate limiter

### Containerization
- **Docker** - Containerization
- **Docker Compose** - Orchestration

---

## 📈 Scalability

Each service can be scaled independently:

```bash
# Scale workout service to 3 instances
docker compose up -d --scale workout-service=3

# Eureka handles load balancing automatically
# API Gateway routes to available instances
```

---

## 🔍 Monitoring Points

### Health Checks
- All services: `/actuator/health`
- Custom metrics: `/actuator/metrics`

### Eureka Dashboard
- URL: http://localhost:8761
- Shows all registered services
- Displays health status

### Kafka Topics
```bash
# View messages
docker compose exec kafka kafka-console-consumer \
  --bootstrap-server localhost:9092 \
  --topic workout-completed \
  --from-beginning
```

### Database Connections
- Auth DB: localhost:5435
- Workout DB: localhost:5436
- Metrics DB: localhost:5437
- Goal DB: localhost:5438

---

## 🎓 Design Patterns

### 1. API Gateway Pattern
- Single entry point
- Centralized authentication
- Request routing

### 2. Service Registry Pattern
- Eureka for service discovery
- Dynamic service locations
- Health monitoring

### 3. Event-Driven Architecture
- Kafka for async communication
- Event sourcing ready
- Eventual consistency

### 4. Circuit Breaker Pattern
- Resilience4j implementation
- Fallback mechanisms
- Prevent cascade failures

### 5. Database per Service
- Independent databases
- No shared data
- Service autonomy

---

## ✨ Key Features

1. **Microservices Architecture**
   - 7 independent services
   - Clear separation of concerns
   - Independent deployment

2. **Service Communication**
   - Synchronous via Feign
   - Asynchronous via Kafka
   - Best of both worlds

3. **API Gateway**
   - Single entry point
   - JWT authentication
   - Request routing

4. **Service Discovery**
   - Automatic registration
   - Dynamic discovery
   - Load balancing

5. **Event-Driven**
   - Real-time events
   - Decoupled services
   - Scalable processing

6. **Resilient**
   - Circuit breakers
   - Fallback logic
   - Graceful degradation

7. **Secure**
   - JWT tokens
   - Encrypted passwords
   - Role-based access

8. **Containerized**
   - Docker images
   - Easy deployment
   - Consistent environments

---

**This is a production-ready microservices architecture! 🚀**

