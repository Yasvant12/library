# Stage 1: Build the application with Maven and Java 18
FROM maven:3.8.7-openjdk-18-slim AS build
WORKDIR /app

# Copy the pom.xml and download the dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy the source code and build the application
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Create the final image with JDK 18 and the built application
FROM openjdk:18-jdk-slim
WORKDIR /app
RUN mkdir /app/qphi
# Copy the jar file from the Maven build stage
COPY --from=build /app/target/qphi-0.0.1.jar /app/app.jar

# Expose the port that your Spring Boot app will run on
EXPOSE 8082

# Run the application
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
