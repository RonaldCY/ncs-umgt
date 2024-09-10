FROM eclipse-temurin:17.0.8.1_1-jre-alpine
RUN apk add argon2-dev
RUN mkdir -p /logs/streams2-p2-base-service
ARG SPRING_PROFILES_ACTIVE
ENV SPRING_PROFILES_ACTIVE $SPRING_PROFILES_ACTIVE
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java","-Dspring.profiles.active=${SPRING_PROFILES_ACTIVE}","-jar","-Djasypt.encryptor.password=${SPRING_SECRET}","/app.jar"]