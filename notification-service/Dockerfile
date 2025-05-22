FROM maven:3.9.4-eclipse-temurin-21

WORKDIR /app

# Zkopíruj jen potřebné pro závislosti
COPY pom.xml .
COPY mvnw .
COPY .mvn .mvn

# Stáhni závislosti dopředu (urychlí start)
RUN ./mvnw dependency:go-offline

# Vstupní příkaz
CMD ["./mvnw", "spring-boot:run"]
