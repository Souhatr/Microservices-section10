FROM eclipse-temurin:21-jdk
#Information around who maintains the image
LABEL "org.opencontainers.image.authors"="souha.com"
# Add the application's jar to the image
COPY target/marque-microservices-0.0.1-SNAPSHOT.jar marque-microservices-0.0.1-SNAPSHOT.jar
# execute the application
ENTRYPOINT ["java", "-jar", "marque-microservices-0.0.1-SNAPSHOT.jar"]