# Use an official OpenJDK runtime as a parent image
FROM openjdk:21-ea-oracle

# Set the working directory in the container
WORKDIR /app

# Copy the application JAR file into the container at /app
COPY target/student-app.jar /app/student-app.jar

# Make port 8080 available to the world outside this container
EXPOSE 8091

# Run the application when the container launches
CMD ["java", "-jar", "/app/student-app.jar"]