FROM maven:3.9.13-eclipse-temurin-25 as builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B package -DskipTests

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=builder /app/target/payment-service-0.0.1-SNAPSHOT.jar ./payment-service.jar
EXPOSE 18083
ENTRYPOINT ["java", "-jar", "payment-service.jar"]
