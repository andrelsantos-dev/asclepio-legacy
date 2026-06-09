# Compile stage
FROM eclipse-temurin:8-jdk-jammy AS build
WORKDIR /app
COPY . .
# set execute permission for gradlew and build the jar
RUN chmod +x gradlew && ./gradlew bootJar

# Execution stage
FROM eclipse-temurin:8-jre-jammy
WORKDIR /app
# Copy the jar generated in the previous stage
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]