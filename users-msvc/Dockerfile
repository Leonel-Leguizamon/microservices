FROM amazoncorretto:23-alpine-jdk
WORKDIR /app

ADD ./target/users-msvc-0.0.1-SNAPSHOT.jar users-msvc.jar

ENTRYPOINT ["java", "-jar", "users-msvc.jar"]