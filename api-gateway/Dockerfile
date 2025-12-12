# Multi-stage build
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build

# Copy parent pom
COPY pom.xml .

# Copy service files
COPY api-gateway/pom.xml ./api-gateway/
COPY api-gateway/src ./api-gateway/src

# Build the specific module
WORKDIR /build/api-gateway
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /build/api-gateway/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
