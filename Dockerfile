# Dockerfile
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY target/userservice-*.jar app.jar
EXPOSE 8001
ENTRYPOINT ["java", "-jar", "app.jar"]
