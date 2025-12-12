# Multi-stage build
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build

# Copy parent pom
COPY pom.xml .

# Copy service files
COPY workout-service/pom.xml ./workout-service/
COPY workout-service/src ./workout-service/src

# Build the specific module
WORKDIR /build/workout-service
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /build/workout-service/target/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
