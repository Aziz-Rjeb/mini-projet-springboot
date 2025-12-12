#!/bin/bash

echo "========================================="
echo "FitTrack Pro - Initializing Sample Data"
echo "========================================="

API_GATEWAY="http://localhost:8080"
AUTH_SERVICE="http://localhost:8081"

echo ""
echo "Step 1: Registering sample user..."
REGISTER_RESPONSE=$(curl -s -X POST "$AUTH_SERVICE/auth/register" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "email": "john@example.com",
    "password": "password123",
    "fullName": "John Doe"
  }')

echo "User registration response:"
echo "$REGISTER_RESPONSE" | jq '.'

# Extract token
TOKEN=$(echo "$REGISTER_RESPONSE" | jq -r '.token')

if [ "$TOKEN" == "null" ] || [ -z "$TOKEN" ]; then
    echo "❌ Failed to get token. User may already exist. Trying login..."
    
    LOGIN_RESPONSE=$(curl -s -X POST "$AUTH_SERVICE/auth/login" \
      -H "Content-Type: application/json" \
      -d '{
        "username": "john_doe",
        "password": "password123"
      }')
    
    TOKEN=$(echo "$LOGIN_RESPONSE" | jq -r '.token')
    
    if [ "$TOKEN" == "null" ] || [ -z "$TOKEN" ]; then
        echo "❌ Failed to authenticate. Exiting."
        exit 1
    fi
fi

echo ""
echo "✅ Authentication successful! Token: ${TOKEN:0:20}..."
echo ""

# Wait for services to be fully ready
echo "Waiting for services to be fully ready..."
sleep 5

echo ""
echo "Step 2: Creating sample exercises..."
EXERCISES=(
  '{"name":"Bench Press","category":"Strength","muscleGroup":"Chest","equipment":"Barbell","description":"Classic chest exercise"}'
  '{"name":"Squat","category":"Strength","muscleGroup":"Legs","equipment":"Barbell","description":"Compound leg exercise"}'
  '{"name":"Deadlift","category":"Strength","muscleGroup":"Back","equipment":"Barbell","description":"Full body compound movement"}'
  '{"name":"Running","category":"Cardio","muscleGroup":"Legs","equipment":"Bodyweight","description":"Cardiovascular exercise"}'
)

for exercise in "${EXERCISES[@]}"; do
    curl -s -X POST "$API_GATEWAY/api/exercises" \
      -H "Authorization: Bearer $TOKEN" \
      -H "Content-Type: application/json" \
      -d "$exercise" > /dev/null
    echo "  ✓ Exercise created"
done

echo ""
echo "Step 3: Creating sample workout session..."
WORKOUT_RESPONSE=$(curl -s -X POST "$API_GATEWAY/api/workouts" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "john_doe",
    "date": "2024-12-01T10:00:00",
    "duration": 60,
    "notes": "Great morning workout"
  }')

WORKOUT_ID=$(echo "$WORKOUT_RESPONSE" | jq -r '.id')
echo "  ✓ Workout created with ID: $WORKOUT_ID"

echo ""
echo "Step 4: Adding exercise sets to workout..."
curl -s -X POST "$API_GATEWAY/api/workouts/$WORKOUT_ID/sets" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "exerciseId": 1,
    "setNumber": 1,
    "reps": 10,
    "weight": 60.0,
    "notes": "First set"
  }' > /dev/null
echo "  ✓ Set 1 added (Bench Press: 60kg × 10)"

curl -s -X POST "$API_GATEWAY/api/workouts/$WORKOUT_ID/sets" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "exerciseId": 1,
    "setNumber": 2,
    "reps": 10,
    "weight": 65.0,
    "notes": "Second set"
  }' > /dev/null
echo "  ✓ Set 2 added (Bench Press: 65kg × 10)"

curl -s -X POST "$API_GATEWAY/api/workouts/$WORKOUT_ID/sets" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "exerciseId": 2,
    "setNumber": 1,
    "reps": 8,
    "weight": 100.0,
    "notes": "Heavy squat"
  }' > /dev/null
echo "  ✓ Set 3 added (Squat: 100kg × 8)"

echo ""
echo "Step 5: Logging weight entry..."
curl -s -X POST "$API_GATEWAY/api/weight" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "john_doe",
    "weight": 80.5,
    "date": "2024-12-01T08:00:00",
    "notes": "Morning weight"
  }' > /dev/null
echo "  ✓ Weight logged: 80.5 kg"

echo ""
echo "Step 6: Creating fitness goals..."
curl -s -X POST "$API_GATEWAY/api/goals" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "john_doe",
    "type": "WEIGHT_LOSS",
    "targetValue": 75.0,
    "currentValue": 80.5,
    "deadline": "2025-03-01",
    "description": "Lose 5.5 kg for summer"
  }' > /dev/null
echo "  ✓ Goal created: Weight Loss (80.5kg → 75.0kg)"

curl -s -X POST "$API_GATEWAY/api/goals" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "john_doe",
    "type": "STRENGTH",
    "targetValue": 100.0,
    "currentValue": 65.0,
    "deadline": "2025-06-01",
    "description": "Bench press 100kg"
  }' > /dev/null
echo "  ✓ Goal created: Strength (65kg → 100kg bench press)"

echo ""
echo "Step 7: Getting progress report..."
sleep 2  # Wait for Kafka events to be processed
PROGRESS_RESPONSE=$(curl -s -X GET "$API_GATEWAY/api/goals/progress-report/john_doe" \
  -H "Authorization: Bearer $TOKEN")

echo ""
echo "Progress Report:"
echo "$PROGRESS_RESPONSE" | jq '.'

echo ""
echo "========================================="
echo "✅ Sample Data Initialized Successfully!"
echo "========================================="
echo ""
echo "Sample User Credentials:"
echo "  Username: john_doe"
echo "  Password: password123"
echo "  Token: $TOKEN"
echo ""
echo "You can now test the APIs with this token!"
echo ""

