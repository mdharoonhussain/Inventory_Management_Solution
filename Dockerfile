FROM openjdk:21-jdk-slim

RUN groupadd -r appuser && useradd -r -g appuser appuser

WORKDIR /app


COPY target/simple-inventory-1.0.0.jar app.jar

RUN chown appuser:appuser app.jar
USER appu
ser

EXPOSE 8080


CMD ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]