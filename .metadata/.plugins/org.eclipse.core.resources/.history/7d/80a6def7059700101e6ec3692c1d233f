FROM openjdk:17-jdk-slim
EXPOSE 8092
ADD target/product-service-0.0.1-SNAPSHOT.jar product-service-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","product-service-0.0.1-SNAPSHOT.jar"]