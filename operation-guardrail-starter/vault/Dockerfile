FROM openjdk:latest
COPY . /app
WORKDIR /app
RUN ./gradlew build
COPY secrets.env /app/secrets.env
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
