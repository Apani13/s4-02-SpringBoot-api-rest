###########
# STAGE 1 #
# Build: compila el proyecto y genera el .jar final
###########
FROM maven:3.9-eclipse-temurin-21 AS build
# ^ Imagen con Maven y JDK 21: suficiente para compilar (pero pesada, por eso es solo para esta etapa)

WORKDIR /app
# ^ Directorio de trabajo dentro del contenedor

# 1/2. Copiamos primero pom.xml y resolvemos dependencias
COPY pom.xml .
RUN mvn -q -e -DskipTests dependency:go-offline
# ^ "Calienta" la caché descargando dependencias sin compilar tests

# 2/2. Copiamos el código fuente y compilamos
COPY src ./src
RUN mvn -q -e clean package -DskipTests
# ^ Genera target/*.jar (fat jar de Spring Boot)

###########
# STAGE 2 #
# Runtime: imagen mínima con solo el JRE y el .jar
###########
FROM eclipse-temurin:21-jre-alpine AS runtime
# ^ JRE 21 en Alpine: ligera y adecuada para producción

# Crea un usuario no root por seguridad
RUN addgroup -S app && adduser -S app -G app
WORKDIR /app

# Copiamos solo el jar desde el stage de build (ruta comodín)
COPY --from=build /app/target/*.jar /app/app.jar

# Variables de entorno útiles en producción
ENV JAVA_OPTS="-XX:MaxRAMPercentage=75 -XX:+UseG1GC" \
    TZ=Europe/Madrid

# Puerto (informativo)
EXPOSE 8080

# (Opcional) Healthcheck simple HTTP
# HEALTHCHECK --interval=30s --timeout=3s --retries=5 CMD wget -qO- http://localhost:8080/actuator/health | grep -q '"status":"UP"' || exit 1

# Ejecuta como usuario no root
USER app

# Comando de arranque: permite inyectar JAVA_OPTS
ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /app/app.jar"]
