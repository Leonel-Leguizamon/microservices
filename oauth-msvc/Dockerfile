FROM amazoncorretto:23-alpine-jdk
WORKDIR /app
EXPOSE 9100
ADD ./target/oauth-msvc-0.0.1-SNAPSHOT.jar oauth-msvc.jar

ENTRYPOINT ["java", "-jar", "oauth-msvc.jar"]