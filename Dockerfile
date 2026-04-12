FROM maven:3.9.5-eclipse-temurin-21 as builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B package -DskipTests

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=builder /app/target/payment-service-0.0.1-SNAPSHOT.jar ./payment-service.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "payment-service.jar"]
