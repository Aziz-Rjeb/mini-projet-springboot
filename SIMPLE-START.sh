#!/bin/bash

# =============================================================================
# FitTrack Pro - Bulletproof Startup Script
# Starts services in stages without health check dependencies
# Run from backend/ folder
# =============================================================================

echo "🚀 FitTrack Pro - Starting All Services"
echo "========================================"
echo ""

# Get script directory
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
cd "$SCRIPT_DIR"

echo "📁 Working directory: $SCRIPT_DIR"
echo ""

# Step 1: Stop and clean everything
echo "🧹 Step 1: Cleaning up..."
docker compose down -v 2>/dev/null || true
echo "✅ Cleanup done"
echo ""

# Step 2: Start databases
echo "🗄️  Step 2: Starting databases..."
docker compose up -d auth-db workout-db metrics-db goal-db
sleep 15
echo "✅ Databases started"
echo ""

# Step 3: Start Kafka infrastructure
echo "📨 Step 3: Starting Kafka..."
docker compose up -d zookeeper
sleep 10
docker compose up -d kafka
sleep 15
echo "✅ Kafka started"
echo ""

# Step 4: Start Eureka (without health check dependency)
echo "🔍 Step 4: Starting Eureka Server..."
docker compose up -d --no-deps eureka-server
sleep 30
echo "✅ Eureka started"
echo ""

# Step 5: Start Config Server
echo "⚙️  Step 5: Starting Config Server..."
docker compose up -d --no-deps config-server
sleep 20
echo "✅ Config Server started"
echo ""

# Step 6: Start business services
echo "💼 Step 6: Starting business services..."
docker compose up -d --no-deps auth-service
sleep 15

docker compose up -d --no-deps workout-service
sleep 15

docker compose up -d --no-deps body-metrics-service
sleep 15

docker compose up -d --no-deps goal-service
sleep 15

docker compose up -d --no-deps api-gateway
sleep 10

echo "✅ All services started"
echo ""

# Step 7: Verify
echo "🔍 Step 7: Verifying services..."
echo ""

docker compose ps

echo ""
echo "========================================"
echo "🎉 FitTrack Pro is Ready!"
echo "========================================"
echo ""
echo "📍 Access URLs:"
echo "   • Eureka:      http://localhost:8761"
echo "   • API Gateway: http://localhost:8080"
echo ""
echo "✅ Test it:"
echo "   curl http://localhost:8081/auth/health"
echo ""
echo "📋 Next Steps:"
echo "   1. Check Eureka: http://localhost:8761"
echo "   2. Run: ./init-sample-data.sh"
echo "   3. Test with Postman collection"
echo ""
echo "🛑 To stop: docker compose down"
echo ""

