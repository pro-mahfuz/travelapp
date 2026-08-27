FROM eclipse-temurin:17-jre-alpine
EXPOSE 8091
COPY target/travel-cab-service-1.0.0.jar travel-cab-service-1.0.0.jar
ENTRYPOINT ["java", "-jar", "travel-cab-service-1.0.0.jar"]
