# ÉTAPE 1 : Build avec Maven
FROM maven:3.9.6-eclipse-temurin-21 AS build

# Dossier de travail
WORKDIR /app

# Copie le pom.xml et télécharge les dépendances
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copie le code source
COPY src ./src

# Compile et crée le JAR (sans tests pour aller plus vite)
RUN mvn clean package -DskipTests


# ÉTAPE 2 : Image finale légère
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copie le JAR depuis l'étape build
COPY --from=build /app/target/*.jar app.jar

# Crée le dossier pour les CVs
RUN mkdir -p uploads/cvs

# Port exposé
EXPOSE 8083

# Lance l'application
ENTRYPOINT ["java", "-jar", "app.jar"]