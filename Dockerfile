# Stage 1: Build com Maven
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /app

# Copia os arquivos do projeto para dentro do container
COPY pom.xml .
COPY src ./src

# Faz o build do projeto e gera o JAR
RUN mvn clean package -DskipTests

# Stage 2: Rodar a aplicação
FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app

# Copia o JAR gerado na etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Expõe a porta da aplicação Spring Boot
EXPOSE 8080

# Comando para rodar a aplicação
ENTRYPOINT ["java","-jar","app.jar"]
