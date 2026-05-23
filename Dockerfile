# =========================================================================
# Stage 1: Maven Build Compiler Environment
# =========================================================================
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app

# Copy POM file and download dependencies to optimize Docker caching layers
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source directories and compile to package executable JAR file
COPY src ./src
RUN mvn clean package -DskipTests

# =========================================================================
# Stage 2: Lightweight Runtime Environment
# =========================================================================
FROM openjdk:17-slim
WORKDIR /app

# Copy the compiled JAR artifact from Stage 1
COPY --from=build /app/target/ecommerce-backend-0.0.1-SNAPSHOT.jar app.jar

# Expose server listener port
EXPOSE 8080

# Run Spring Boot Application with optimized JVM memory boundaries
ENTRYPOINT ["java", "-XX:+UseG1GC", "-jar", "app.jar"]
