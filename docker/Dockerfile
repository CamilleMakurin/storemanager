# Use a base image with Java
FROM alpine/java:21.0.4-jdk

# Set the working directory inside the container
WORKDIR /app

# Copy the built JAR file from the target directory to the container
COPY ../server/build/libs/server-1.0.0.jar app.jar

# Default application profile if not passed through UP command
ENV SPRING_PROFILES_ACTIVE=ftest
# Expose the port that your application runs on
EXPOSE 9191

# Command to run the JAR file
ENTRYPOINT ["java","-Dspring.profiles.active=${SPRING_PROFILES_ACTIVE}", "-jar", "app.jar"]
