FROM openjdk:17-jdk-slim-bullseye AS build

WORKDIR /app

# Install required tools
RUN apt-get update && apt-get install -y \
    procps \
    unzip \
    && rm -rf /var/lib/apt/lists/*

# Copy Gradle wrapper and build files
COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./

# Make wrapper executable
RUN chmod +x gradlew

# Download dependencies (caches them)
RUN ./gradlew build --dry-run

# Copy source code
COPY src ./src

# Build the jar
RUN ./gradlew bootJar -x test


FROM openjdk:17

WORKDIR /app

ARG DEPENDENCY=/app/target/dependency

# Copy the jar produced by Gradle
COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]