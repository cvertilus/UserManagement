LABEL authors="LKD-Monitoreo"
FROM openjdk:17
ARG JAR_FILE=target/usermanagement.jar
COPY ${JAR_FILE} userManagement.jar
ENTRYPOINT ["java", "-jar", "userManagement.jar"]
EXPOSE 8081
ENTRYPOINT ["top", "-b"]