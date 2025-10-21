# Microservice Renault Garage

## Description
Ce projet est un microservice Spring Boot pour gérer les garages, véhicules et accessoires Renault.  
Il permet de :

- Créer, modifier, supprimer et lister les garages.
- Ajouter, modifier, supprimer et lister les véhicules d’un garage.
- Ajouter, modifier, supprimer et lister les accessoires d’un véhicule.
- Rechercher des garages selon le type de véhicule ou la disponibilité d’un accessoire.
- Publier un événement Kafka lors de la création d’un véhicule et consommer ces événements via un consumer.

La persistance est assurée par **PostgreSQL**, et Kafka est utilisé pour la publication/consommation d’événements.

---

## Prérequis

- Docker & Docker Compose
- Java 17 / Maven
- Postman ou curl pour tester les endpoints REST

---

### Étape 1 : Cloner le projet
```bash
git clone <URL_DU_PROJET>
cd <NOM_DU_PROJET>

### Étape 2 : Compiler le projet
mvn clean package -DskipTests

Étape 3 : Construire l’image Docker du microservice
docker build -t garage-service-image .

Étape 4 : Lancer les containers avec Docker Compose
docker-compose up -d

Étape 5 : Vérifier que les containers tournent
docker ps
