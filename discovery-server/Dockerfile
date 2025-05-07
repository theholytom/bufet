FROM ubuntu:latest
LABEL authors="drda64"

# Build stage
FROM maven:3.9.4-eclipse-temurin-21 AS builder

# Nastav pracovní složku
WORKDIR /app

# Zkopíruj projektové soubory
COPY pom.xml .
COPY src ./src

# Buildni projekt (přeskočí testy, můžeš změnit)
RUN mvn clean package -DskipTests

# Run stage - výsledný image
FROM eclipse-temurin:21-jre

# Nastav pracovní složku
WORKDIR /app

# Zkopíruj sestavený JAR
COPY --from=builder /app/target/discovery-server-0.0.1-SNAPSHOT.jar app.jar

# Nastav příkaz ke spuštění
ENTRYPOINT ["java", "-jar", "app.jar"]
