FROM amazoncorretto:23-alpine-jdk
WORKDIR /app
EXPOSE 9411

ADD ./zipkin.jar zipkin-server.jar

ENTRYPOINT ["java", "-jar", "zipkin-server.jar"]
