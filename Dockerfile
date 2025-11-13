# Rəsmi OpenJDK 17 görüntüsündən istifadə et
FROM openjdk:17-jdk-slim

# Konteyner içində iş qovluğunu təyin et
WORKDIR /app

# JAR faylını konteynerə kopyala
COPY ./build/libs/LibraryManagementSystem-0.0.1-SNAPSHOT.jar /app/app.jar

# 8080 portunu aç
EXPOSE 8080

# Tətbiqi işə salmaq üçün komanda
CMD ["java", "-jar", "app.jar"]

