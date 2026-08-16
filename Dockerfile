# Imagen base: JRE 17 (Alpine, ligera).
FROM eclipse-temurin:17-jre-alpine

# Etiquetas informativas.
LABEL maintainer="BNK infra-builder"
LABEL description="Netflix Eureka Service Discovery server for the BNK microservices platform"

WORKDIR /app

# Copia el jar generado por `mvn package` (spring-boot-maven-plugin).
COPY target/*.jar app.jar

# Eureka Server escucha en 8761.
EXPOSE 8761

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
