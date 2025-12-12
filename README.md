# 🏋️ FitTrack Pro - Microservices Fitness Tracking Platform

A complete Spring Boot microservices application for fitness tracking, featuring service discovery, API gateway, event-driven architecture, and more!

---

## 🎯 Quick Start

### Run the Project (One Command!)

```bash
./SIMPLE-START.sh
```

Wait 3-4 minutes, then access:
- **Eureka Dashboard**: http://localhost:8761
- **API Gateway**: http://localhost:8080

---

## 📁 Project Structure

```
mini-projet-spring/
│
├── backend/                              # All microservices
│   ├── eureka-server/                    # Service Discovery (8761)
│   ├── config-server/                    # Configuration (8888)
│   ├── api-gateway/                      # API Gateway (8080)
│   ├── auth-service/                     # Authentication (8081)
│   ├── workout-service/                  # Workouts (8082)
│   ├── body-metrics-service/             # Metrics (8083)
│   ├── goal-service/                     # Goals (8084)
│   └── README.md                         # Backend documentation
│
├── docker-compose.yml                    # Docker orchestration
├── settings.xml                          # Maven settings
├── .gitignore
│
├── SIMPLE-START.sh                       # ⭐ Main startup script
├── init-sample-data.sh                   # Initialize test data
│
├── START-HERE.md                         # 📖 Read this first!
├── README.md                             # This file
├── ARCHITECTURE.md                       # System architecture
├── PRESENTATION-GUIDE.md                 # Demo guide
│
└── FitTrack-Pro-Postman-Collection.json  # API testing
```

---

## 🏗️ Architecture

### Services

| Service | Port | Purpose |
|---------|------|---------|
| **Eureka Server** | 8761 | Service discovery & registration |
| **Config Server** | 8888 | Centralized configuration |
| **API Gateway** | 8080 | Single entry point, JWT validation |
| **Auth Service** | 8081 | User authentication |
| **Workout Service** | 8082 | Exercise & workout tracking |
| **Body Metrics** | 8083 | Weight & body measurements |
| **Goal Service** | 8084 | Goals & progress aggregation |

### Infrastructure

- **4 PostgreSQL Databases** (ports 5435-5438)
- **Apache Kafka** (port 9092) for event streaming
- **Zookeeper** (port 2181) for Kafka coordination

---

## 🔄 Communication Patterns

### Synchronous (Feign Client)
```
Goal Service → Workout Service (fetch workouts)
Goal Service → Body Metrics Service (fetch metrics)
```

### Asynchronous (Kafka Events)
```
Workout Service → workout-completed → Goal Service
Body Metrics → weight-logged → Goal Service
Workout Service → personal-record-achieved → Goal Service
```

---

## 🚀 Getting Started

### Prerequisites
- Docker & Docker Compose
- Ports 8080-8084, 8761, 5435-5438, 9092, 2181 available

### 1. Start All Services
```bash
./SIMPLE-START.sh
```

### 2. Verify Services
```bash
# Check all services are running
docker compose ps

# View Eureka Dashboard
open http://localhost:8761
```

### 3. Initialize Sample Data
```bash
./init-sample-data.sh
```

Creates test user: `john_doe` / `password123`

### 4. Test the API

**Register a User:**
```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "test123",
    "fullName": "Test User"
  }'
```

**Login:**
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "test123"
  }'
```

**Create Workout (use token from login):**
```bash
TOKEN="your_jwt_token_here"

curl -X POST http://localhost:8080/api/workouts \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "testuser",
    "date": "2024-12-11T10:00:00",
    "duration": 60,
    "notes": "Great workout!"
  }'
```

---

## 📊 Monitoring

### View Logs
```bash
# All services
docker compose logs -f

# Specific service
docker compose logs -f auth-service

# Check Kafka events
docker compose logs goal-service | grep "Received"
```

### Check Service Health
```bash
curl http://localhost:8081/auth/health
curl http://localhost:8082/api/workouts/health
```

### Eureka Dashboard
Open http://localhost:8761 to see all registered services

---

## 🛑 Stop Services

```bash
# Stop all (keep data)
docker compose down

# Stop all and remove data
docker compose down -v
```

---

## 🎓 Technologies

- **Spring Boot 3.2.1** - Application framework
- **Spring Cloud 2023.0.0** - Microservices tools
- **Spring Security + JWT** - Authentication
- **Spring Data JPA** - Database access
- **Spring Kafka** - Event streaming
- **PostgreSQL 15** - Database
- **Netflix Eureka** - Service discovery
- **OpenFeign** - REST client
- **Resilience4j** - Circuit breaker
- **Docker & Docker Compose** - Containerization

---

## 📚 Documentation

- **START-HERE.md** - Quick start guide (read first!)
- **ARCHITECTURE.md** - Detailed architecture
- **PRESENTATION-GUIDE.md** - Demo script
- **backend/README.md** - Backend services overview

---

## ✨ Key Features

✅ **Complete Microservices Architecture** (7 services)
✅ **Service Discovery** with Eureka
✅ **API Gateway** with JWT authentication
✅ **Event-Driven** with Kafka
✅ **Feign Client** for inter-service communication
✅ **Circuit Breaker** pattern (Resilience4j)
✅ **Database per Service** (4 PostgreSQL instances)
✅ **Docker Containerization**
✅ **Health Checks & Monitoring**
✅ **One-Command Startup**

---

## 🎤 For Presentation

1. **Show Architecture**: Eureka Dashboard
2. **Demo Authentication**: Register & Login
3. **Create Workout**: Via Postman
4. **Show Kafka Events**: Check logs
5. **Progress Report**: Feign Client demo
6. **Explain Design Patterns**: Gateway, Discovery, Events, Circuit Breaker

See **PRESENTATION-GUIDE.md** for detailed demo script.

---

## 📝 API Endpoints

### Authentication (Port 8081)
- `POST /auth/register` - Register user
- `POST /auth/login` - Login user
- `GET /auth/health` - Health check

### Workouts (Port 8082)
- `POST /api/workouts` - Create workout
- `GET /api/workouts/{userId}` - Get user workouts
- `POST /api/exercises` - Create exercise
- `GET /api/exercises` - List exercises
- `POST /api/personal-records` - Log personal record

### Body Metrics (Port 8083)
- `POST /api/weight` - Log weight
- `GET /api/weight/{userId}` - Get weight history
- `POST /api/measurements` - Log body measurements
- `GET /api/metrics/{userId}/daily` - Get daily metrics

### Goals (Port 8084)
- `POST /api/goals` - Create goal
- `GET /api/goals/{userId}` - Get user goals
- `PUT /api/goals/{id}` - Update goal
- `GET /api/goals/progress-report/{userId}` - Get progress (Feign demo!)

**All endpoints (except auth) require JWT token in Authorization header**

---

## 🔧 Development

### Work on a Service
```bash
cd backend/auth-service/
# Edit code in src/
```

### Rebuild a Service
```bash
docker compose build auth-service
docker compose up -d auth-service
```

### View Database
```bash
# Connect to auth database
docker exec -it fittrack-auth-db psql -U fittrack -d authdb
```

---

## 🎉 Success!

You now have a **production-ready microservices application** with:
- 7 Spring Boot services
- Service discovery & API gateway
- JWT security
- Event-driven architecture
- Circuit breaker pattern
- Multiple databases
- Docker containerization

**Ready for your presentation! 🚀**

---

**Built with ❤️ for academic excellence!**
