# Stage 1: Build the Spring Boot jar with Maven and Java 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy pom first, so dependencies download is cached
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build, tests already run locally
COPY src ./src
RUN mvn package -DskipTests -B

# Stage 2: Run only the jar on a small Java runtime
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# Render gives PORT environment variable, Spring Boot reads it
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]