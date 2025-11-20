FROM eclipse-temurin:17-jdk-alpine
EXPOSE 9099

COPY target/email_sent.jar email_sent_destination.jar

ENTRYPOINT [ "java","-jar","email_sent_destination.jar"]