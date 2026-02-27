# base image for java 17
FROM eclipse-temurin:17-jdk-alpine
# set working directory inside the container
WORKDIR /app
# copy the jar file from the target directory to the container
COPY target/*.jar app.jar

EXPOSE 8080
# command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]