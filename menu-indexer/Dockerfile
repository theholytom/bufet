FROM maven:3.9.4-eclipse-temurin-21

WORKDIR /app

# Zkopíruj pouze konfigurační soubory, aby se zrychlilo sestavení závislostí
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

# Stáhni závislosti (nebude se muset dělat pokaždé)
RUN ./mvnw dependency:go-offline

# Nakonec přepni se zpět na hlavní kontext (bind mount přepíše zbytek)
CMD ["./mvnw", "spring-boot:run"]