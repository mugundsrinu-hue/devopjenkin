FROM eclipse-temurin:17
COPY target/devopjenkin.jar devopjenkin.jar
CMD ["java","-jar","devopjenkin.jar"]