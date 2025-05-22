FROM ubuntu:latest
LABEL authors="drda64"

# 1. Stage: Build application
FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app

# Zkopíruj pom.xml a stáhni závislosti (kvůli cache)
COPY pom.xml .
RUN mvn dependency:go-offline

# Zkopíruj celý projekt a sestav ho
COPY . .
RUN mvn clean package -DskipTests

# 2. Stage: Run application
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Zkopíruj sestavený JAR z první fáze
COPY --from=builder /app/target/api-gateway-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]