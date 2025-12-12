# 🚀 FitTrack Pro - START HERE

## 📍 Everything is in the Backend Folder

All project files are now consolidated in this `backend/` folder for maximum simplicity.

---

## ⚡ Quick Start

### 1. Navigate to Backend Folder
```bash
cd /home/aziz-rjeb/mini-projects/mini-projet-spring/backend
```

### 2. Start All Services (ONE COMMAND!)
```bash
./SIMPLE-START.sh
```

**Wait 3-4 minutes** for all services to start.

### 3. Verify Everything Works
```bash
# Check Eureka Dashboard
open http://localhost:8761

# Check service status
docker compose ps
```

### 4. Initialize Sample Data
```bash
./init-sample-data.sh
```

Creates test user: `john_doe` / `password123`

---

## 📁 Project Structure

```
backend/
├── Services (7 microservices):
│   ├── eureka-server/              Port 8761
│   ├── config-server/              Port 8888
│   ├── api-gateway/                Port 8080
│   ├── auth-service/               Port 8081
│   ├── workout-service/            Port 8082
│   ├── body-metrics-service/       Port 8083
│   └── goal-service/               Port 8084
│
├── Configuration:
│   ├── docker-compose.yml          Docker orchestration
│   ├── pom.xml                     Parent POM
│   └── settings.xml                Maven settings
│
├── Scripts:
│   ├── SIMPLE-START.sh             ⭐ Main startup
│   └── init-sample-data.sh         Test data
│
├── Documentation:
│   ├── START-HERE.md               This file
│   ├── README.md                   Main docs
│   ├── ARCHITECTURE.md             Architecture
│   └── PRESENTATION-GUIDE.md       Demo guide
│
└── FitTrack-Pro-Postman-Collection.json
```

---

## 🎯 Access URLs

| Service | URL |
|---------|-----|
| Eureka Dashboard | http://localhost:8761 |
| API Gateway | http://localhost:8080 |
| Auth Service | http://localhost:8081 |
| Workout Service | http://localhost:8082 |
| Body Metrics | http://localhost:8083 |
| Goal Service | http://localhost:8084 |

---

## 🧪 Quick Test

### Login
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "password123"
  }'
```

### Create Workout (use token from login)
```bash
TOKEN="your_jwt_token"

curl -X POST http://localhost:8080/api/workouts \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "john_doe",
    "date": "2024-12-11T10:00:00",
    "duration": 45,
    "notes": "Morning workout"
  }'
```

---

## 📚 Key Commands

```bash
# Start everything
./SIMPLE-START.sh

# Check status
docker compose ps

# View logs
docker compose logs -f [service-name]

# Stop everything
docker compose down

# Stop and remove data
docker compose down -v

# Initialize data
./init-sample-data.sh
```

---

## 🎤 For Presentation

1. **Show Structure**: Navigate to backend/
2. **Start Services**: `./SIMPLE-START.sh`
3. **Show Eureka**: http://localhost:8761
4. **Test API**: Use Postman collection
5. **Show Kafka**: `docker compose logs goal-service | grep Received`

See **PRESENTATION-GUIDE.md** for detailed demo script.

---

## 📖 Documentation

- **START-HERE.md** (this file) - Quick start
- **README.md** - Complete documentation
- **ARCHITECTURE.md** - System architecture
- **PRESENTATION-GUIDE.md** - Demo guide

---

## ✨ Everything in One Place!

All project files are here in the backend folder:
- ✅ All 7 microservices
- ✅ Docker configuration
- ✅ Startup scripts
- ✅ Documentation
- ✅ Postman collection

**Simple and organized! 🎉**

---

**Ready to run? Just do:**
```bash
cd /home/aziz-rjeb/mini-projects/mini-projet-spring/backend
./SIMPLE-START.sh
```

**That's it! 🚀**
