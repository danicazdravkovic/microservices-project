FROM openjdk:17

#Target folder se kopira u kontejner i zove se app.jar
COPY target/*.jar app.jar

#Kada se pokrece kontejner gadja se /app.jar fajl
ENTRYPOINT ["java","-jar","/app.jar"]