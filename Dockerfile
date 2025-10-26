# Use official OpenJDK as a parent image
FROM openjdk:21-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the Maven build artifact (JAR) from the local machine to the container
COPY target/DistributedDatabase-0.0.1-SNAPSHOT.jar app.jar

# Expose the port the app will run on (default Spring Boot port)
EXPOSE 8080

# Define the command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
