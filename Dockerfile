FROM openjdk:8
ENV LANG C.UTF-8
WORKDIR /app
COPY target/server-1.0-SNAPSHOT.jar /app
EXPOSE 8081
CMD ["java", "-jar", "/app/server-1.0-SNAPSHOT.jar"]