FROM eclipse-temurin:25-jdk AS build

WORKDIR /workspace
COPY . .
RUN ./gradlew --no-daemon :server:bootJar

FROM eclipse-temurin:25-jre

WORKDIR /app
COPY --from=build /workspace/server/build/libs/server.jar /app/app.jar
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]