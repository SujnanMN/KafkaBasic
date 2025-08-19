FROM openjdk:latest
LABEL authors="sujna"
ADD target/demo.jar demo.jar
ENTRYPOINT ["java","-jar","/demo.jar"]
EXPOSE 8081