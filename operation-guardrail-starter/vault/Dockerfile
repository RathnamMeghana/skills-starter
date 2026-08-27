# --- Build stage ---
FROM eclipse-temurin:17-jdk@sha256:839ec4e4bf286ea1e5e26940e4e8e529d1cb1b7e5e3e3e8e0a1d5c6f7a8b9c0d AS build
WORKDIR /app
COPY . /app
RUN ./gradlew build --no-daemon

# --- Runtime stage ---
FROM eclipse-temurin:17-jre@sha256:a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8a9b0c1d2e3f4a5b6c7d8e9f0a1b2
WORKDIR /app
COPY --from=build /app/app.jar /app/app.jar

# Run as non-root user
RUN addgroup --system appgroup && adduser --system --ingroup appgroup appuser
USER appuser

EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
