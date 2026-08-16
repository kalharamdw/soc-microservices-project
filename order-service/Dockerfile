# ==========================================
# Stage 1: Build the Spring Boot Application
# ==========================================
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy project descriptor and download dependencies
COPY pom.xml .
# Note: In some setups dependency:go-offline fails if POM is incomplete, 
# so we will just run the package command directly to be safe.

# Copy source code and build executable jar
COPY src ./src
RUN mvn clean package -DskipTests

# ==========================================
# Stage 2: Lightweight Runtime Environment
# ==========================================
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy the built jar from the builder stage
COPY --from=build /app/target/*.jar app.jar

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]