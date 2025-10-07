#FROM openjdk:21-ea-oracle
#LABEL authors="revanna7226"
#ADD target/docker-demo.jar docker-demo.jar
#ENTRYPOINT ["java", "-jar", "docker-demo.jar"]


# Use an official OpenJDK runtime as a parent image
FROM openjdk:21-ea-oracle

# Set the working directory in the container
WORKDIR /app

# Copy the application JAR file into the container at /app
COPY target/docker-demo.jar /app/docker-demo.jar

# Make port 8080 available to the world outside this container
EXPOSE 8080

# Run the application when the container launches
CMD ["java", "-jar", "/app/docker-demo.jar"]