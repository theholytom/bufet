FROM maven:3.9.4-eclipse-temurin-21
WORKDIR /app

COPY pom.xml .
COPY mvnw .
COPY .mvn .mvn
RUN chmod +x mvnw
RUN ./mvnw dependency:go-offline

COPY . .

CMD ["./mvnw", "spring-boot:run"]
