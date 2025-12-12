# Multi-stage build
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build

# Copy parent pom
COPY pom.xml .

# Copy service files
COPY auth-service/pom.xml ./auth-service/
COPY auth-service/src ./auth-service/src

# Build the specific module
WORKDIR /build/auth-service
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /build/auth-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
