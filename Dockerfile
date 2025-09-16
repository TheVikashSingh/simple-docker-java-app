FROM eclipse-temurin:17
COPY target/table-of-1337-0.0.1-SNAPSHOT.jar table-of-1337-0.0.1.jar
ENTRYPOINT ["java", "-jar", "/table-of-1337-0.0.1.jar"]