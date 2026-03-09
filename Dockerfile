# syntax=docker/dockerfile:1.7

############################################
# Stage 1: Build (with Maven)
############################################
FROM maven:3.9.9-eclipse-temurin-17 AS maven_build
WORKDIR /workspace

# Copy only POMs first to leverage Docker layer caching
COPY pom.xml .
COPY api/pom.xml api/
COPY util/pom.xml util/
COPY microservices/user_profile_microservice/pom.xml microservices/user_profile_microservice/
COPY microservices/user_profile_microservice/domain/pom.xml microservices/user_profile_microservice/domain/
COPY microservices/user_profile_microservice/application/pom.xml microservices/user_profile_microservice/application/
COPY microservices/user_profile_microservice/infrastructure/pom.xml microservices/user_profile_microservice/infrastructure/
COPY microservices/golibe_fx_composite_microservice/pom.xml microservices/golibe_fx_composite_microservice/

# Copy full source code for all modules declared in the root POM
COPY api/ api/
COPY util/ util/
COPY microservices/user_profile_microservice/ microservices/user_profile_microservice/
COPY microservices/golibe_fx_composite_microservice/ microservices/golibe_fx_composite_microservice/

# Build the user_profile_microservice (and its dependencies)
# MAVEN_PROFILES can be passed as build-arg (e.g., --build-arg MAVEN_PROFILES=jdbc-persistence)
ARG MAVEN_PROFILES
RUN --mount=type=cache,target=/root/.m2,sharing=locked \
    mvn -B -ntp -Dmaven.test.skip=true ${MAVEN_PROFILES:+-P${MAVEN_PROFILES}} \
        -pl microservices/user_profile_microservice/infrastructure -am \
        clean package

############################################
# Stage 2: Runtime (minimal image)
############################################
FROM eclipse-temurin:17-jre-jammy AS runtime
WORKDIR /app

# JVM tuning (ZGC, memory ratios, timezone)
ENV JAVA_TOOL_OPTIONS="-XX:+UseZGC -XX:InitialRAMPercentage=15 -XX:MaxRAMPercentage=75 -Duser.timezone=UTC"

# Copy fat JAR from build stage
COPY --from=maven_build /workspace/microservices/user_profile_microservice/infrastructure/target/*.jar ./app.jar

# Match service port (user_profile_microservice = 7000)
EXPOSE 7000

# Start the Spring Boot app
ENTRYPOINT ["java","-jar","/app/app.jar"]
