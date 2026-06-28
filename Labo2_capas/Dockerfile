# ============================================
# Etapa 1: compilar la aplicación con Maven
# ============================================
FROM maven:3.9.9-eclipse-temurin-21-alpine AS builder

WORKDIR /app

# Copiamos primero el pom para aprovechar la caché
COPY pom.xml .

RUN mvn dependency:go-offline -B

# Copiamos el código fuente
COPY src ./src

# Compilamos la aplicación
# Los tests ya se ejecutan previamente en CI
RUN mvn clean package -DskipTests


# ============================================
# Etapa 2: ejecutar la aplicación
# ============================================
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Crear usuario sin privilegios root
RUN addgroup -S spring && adduser -S spring -G spring

# Copiar únicamente el JAR generado
COPY --from=builder --chown=spring:spring /app/target/*.jar app.jar

# Ejecutar como usuario no root
USER spring:spring

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]