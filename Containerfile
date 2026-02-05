FROM registry.access.redhat.com/ubi9/openjdk-21-runtime

WORKDIR /app

COPY target/demo-1.0.0.jar app.jar

EXPOSE 8080
USER 1001

ENTRYPOINT ["java", "-jar", "app.jar"]
