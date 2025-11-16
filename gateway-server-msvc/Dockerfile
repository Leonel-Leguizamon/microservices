FROM amazoncorretto:23-alpine-jdk
WORKDIR /app
EXPOSE 8088

ADD ./target/gateway-server-msvc-0.0.1-SNAPSHOT.jar gateway-server.jar

ENTRYPOINT ["java", "-jar", "gateway-server.jar"]