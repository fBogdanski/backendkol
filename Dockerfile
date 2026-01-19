FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Etap uruchamiania
FROM eclipse-temurin:21-jre
WORKDIR /app
# Kopiujemy jar z etapu build
COPY --from=build /app/target/*.jar app.jar
# Folder na dane CSV
RUN mkdir /data
ENTRYPOINT ["java", "-jar", "app.jar"]