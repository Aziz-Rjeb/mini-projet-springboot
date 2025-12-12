# Multi-stage build with dependency caching
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build

# Copy parent pom and service pom first for dependency caching
COPY pom.xml .
COPY eureka-server/pom.xml ./eureka-server/

# Download dependencies separately for better caching
WORKDIR /build/eureka-server
RUN mvn dependency:go-offline -B || true

# Copy source code
COPY eureka-server/src ./src

# Build with offline mode using cached dependencies
RUN mvn clean package -DskipTests -B

# Runtime stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /build/eureka-server/target/*.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]
