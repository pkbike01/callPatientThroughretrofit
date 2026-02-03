# Use Maven with JDK 17 to build the project
FROM maven:3.8.3-openjdk-17 AS build

# Set the working directory
WORKDIR /home/app

# Copy the source code and pom.xml
COPY src /home/app/src
COPY pom.xml /home/app/

# Build the application, skipping tests
RUN mvn clean package -DskipTests

# Use a lightweight OpenJDK 17 runtime for the final image
FROM maven:3.8.3-openjdk-17

# Copy the built JAR file from the build stage
COPY --from=build /home/app/target/CorePatient-0.0.1-SNAPSHOT.jar /temp/corepatient.jar

# Expose port 80
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "/temp/corepatient.jar"]
