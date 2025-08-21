FROM eclipse-temurin:17.0.8.1_1-jre-alpine
RUN apk add argon2-dev --no-check-certificate
RUN mkdir -p /logs/streams2-p2-user-management-service
ARG SPRING_PROFILES_ACTIVE
ENV SPRING_PROFILES_ACTIVE $SPRING_PROFILES_ACTIVE
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java","-Dspring.profiles.active=${SPRING_PROFILES_ACTIVE}","-jar","-Djasypt.encryptor.password=${SPRING_SECRET}","/app.jar"]