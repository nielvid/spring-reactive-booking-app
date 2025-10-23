FROM openjdk:17-jdk-alpine
WORKDIR /app
COPY target/myapp.jar /app/myapp.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "myapp.jar"]
# This Dockerfile sets up a Java 17 environment using the OpenJDK Alpine image,
# copies the application JAR file into the container, exposes port 8080,
# and defines the command to run the application.