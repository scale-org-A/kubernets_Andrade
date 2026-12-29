FROM openjdk:17.0.2 AS builder
WORKDIR /app

COPY ./.mvn ./.mvn
COPY ./mvnw .
COPY ./pom.xml .

RUN ./mvnw dependency:go-offline

COPY ./src ./src
RUN  ./mvnw clean package -DskipTests

FROM openjdk:17.0.2
WORKDIR /app

COPY --from=builder /app/target/micro_asignatura-0.0.1-SNAPSHOT.jar .

EXPOSE 8003

ENTRYPOINT ["java", "-jar", "./target/micro_asignatura-0.0.1-SNAPSHOT.jar"]