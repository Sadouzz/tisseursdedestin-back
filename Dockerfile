# syntax=docker/dockerfile:1

# ─── Étape 1 : build avec Maven ──────────────────────────────────────────────
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Wrapper + POM d'abord : les dépendances restent en cache tant que pom.xml ne change pas
COPY mvnw pom.xml ./
COPY .mvn .mvn
# sed : protège contre des fins de ligne CRLF si le dépôt est cloné sous Windows
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw
RUN --mount=type=cache,target=/root/.m2 ./mvnw dependency:go-offline -B -q

# Code source, puis packaging (sans les tests)
COPY src src
RUN --mount=type=cache,target=/root/.m2 ./mvnw package -DskipTests -B -q \
    && cp "$(ls target/*.jar | grep -v -- '-plain.jar' | head -n 1)" app.jar

# ─── Étape 2 : runtime léger ─────────────────────────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Utilisateur non-root
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

COPY --from=build --chown=spring:spring /app/app.jar app.jar

# JVM adaptée aux conteneurs (mémoire calculée selon la limite du conteneur)
ENV JAVA_OPTS="-XX:MaxRAMPercentage=75.0 -XX:+UseContainerSupport -Djava.security.egd=file:/dev/./urandom" \
    TZ=Africa/Dakar

# 9090 par défaut ; les hébergeurs type Render injectent $PORT
EXPOSE 9090

ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -Dserver.port=${PORT:-9090} -jar app.jar"]
