# Multi-stage build para otimização
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copia apenas os arquivos de dependência primeiro (para cache de layers)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copia o código fonte e compila
COPY src ./src
RUN mvn clean package -DskipTests

# Imagem final otimizada
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Instala curl para health checks
RUN apk add --no-cache curl

# Cria usuário não-root para segurança
RUN addgroup -g 1001 -S appuser && adduser -u 1001 -S appuser -G appuser

# Copia o JAR da etapa de build
COPY --from=build /app/target/*.jar app.jar

# Cria diretório de logs
RUN mkdir -p /app/logs && chown -R appuser:appuser /app

USER appuser

# Configurações JVM otimizadas
ENV JAVA_OPTS="-Xmx512m -Xms256m -XX:+UseG1GC -XX:+UseContainerSupport"

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]