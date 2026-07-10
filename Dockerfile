# Build stage
FROM eclipse-temurin:17-jdk-jammy AS build
WORKDIR /app

# Copy wrapper and configuration files
COPY gradle /app/gradle
COPY gradlew /app/gradlew
COPY settings.gradle /app/settings.gradle
COPY build.gradle /app/build.gradle

# Warm up dependencies
RUN ./gradlew dependencies --no-daemon || true

# Copy source code and build
COPY src /app/src
RUN ./gradlew build -x test --no-daemon

# Run stage
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar

# Hugging Face Spaces runs on port 7860 by default
ENV SERVER_PORT=7860
EXPOSE 7860

ENTRYPOINT ["java", "-jar", "app.jar"]
