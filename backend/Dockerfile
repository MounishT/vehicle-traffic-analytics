FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests -B

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S vta && adduser -S vta -G vta
COPY --from=build /app/target/*.jar app.jar
RUN chown -R vta:vta /app
USER vta
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
