FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/Spring-boot-crud-eks.jar Spring-boot-crud-eks.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "Spring-boot-crud-eks.jar"]