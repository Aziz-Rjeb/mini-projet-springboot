# Multi-stage build
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build

# Copy parent pom
COPY pom.xml .

# Copy service files
COPY body-metrics-service/pom.xml ./body-metrics-service/
COPY body-metrics-service/src ./body-metrics-service/src

# Build the specific module
WORKDIR /build/body-metrics-service
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /build/body-metrics-service/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
