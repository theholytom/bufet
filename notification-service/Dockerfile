FROM ubuntu:latest
LABEL authors="drda64"

# Fáze pro build
FROM maven:3.9.4-eclipse-temurin-21 AS builder

# Nastavení pracovního adresáře
WORKDIR /app

# Zkopírování souboru pom.xml a složky src do kontejneru
COPY pom.xml .
COPY src ./src

# Sestavení aplikace (přeskočí testy, pokud nechceš běžet testy, můžeš změnit -DskipTests)
RUN mvn clean package -DskipTests

# Fáze pro běh aplikace
FROM eclipse-temurin:21-jre

# Nastavení pracovního adresáře
WORKDIR /app

# Zkopírování výsledného JAR souboru do běhové fáze
COPY --from=builder /app/target/notification-service-0.0.1-SNAPSHOT.jar app.jar

# Příkaz pro spuštění aplikace
ENTRYPOINT ["java", "-jar", "app.jar"]
