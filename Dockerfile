# ---------- STAGE 1: BUILD ----------
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copia só o pom primeiro (cache de dependências)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copia o resto do projeto
COPY src ./src

# Gera o .jar
RUN mvn clean package -DskipTests


# ---------- STAGE 2: RUNTIME ----------
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copia o jar gerado
COPY --from=build /app/target/*.jar app.jar

# Porta padrão (Render usa dinâmica, mas isso documenta)
EXPOSE 8080

# IMPORTANTE para cloud (porta dinâmica)
ENV PORT=8080

# Start da aplicação
ENTRYPOINT ["sh", "-c", "java -Dserver.port=$PORT -jar app.jar"]