FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q package

FROM tomcat:9.0-jdk17-temurin
COPY --from=build /app/target/loja-web-jdbc.war /usr/local/tomcat/webapps/ROOT.war
