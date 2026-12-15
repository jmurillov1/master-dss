FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Tests run in scan.sh and in the test command, not in the image build
RUN mvn -q -B -Dmaven.test.skip=true package

FROM eclipse-temurin:25-jre
COPY --from=build /app/target/bank-api.jar /app.jar
# Fictitious files served by /api/statements
COPY data /data
USER 1001:1001
ENTRYPOINT ["java", "-jar", "/app.jar"]
