FROM openjdk:21-oracle
COPY build/libs/enefit-1.0-SNAPSHOT.jar /usr
WORKDIR /usr
RUN sh -c "touch enefit-1.0-SNAPSHOT.jar"
ENTRYPOINT ["java", "-jar", "enefit-1.0-SNAPSHOT.jar"]