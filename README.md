# TP19 - Architecture Microservices avec Spring Cloud

## 📋 Description
Architecture de microservices complète pour la gestion de clients et voitures utilisant Spring Cloud Netflix, Eureka pour la découverte de services, et Spring Cloud Gateway pour le routage API.

## 🏗️ Architecture

### Composants du Système

#### 1. **Eureka-Server** (Port 8761)
- **Rôle** : Serveur de découverte de services
- **Technologie** : Spring Cloud Netflix Eureka Server
- **Responsabilités** :
  - Enregistrement des microservices
  - Découverte dynamique des services
  - Interface web de monitoring

#### 2. **API Gateway** (Port 8888)
- **Rôle** : Point d'entrée unique pour tous les clients
- **Technologie** : Spring Cloud Gateway
- **Responsabilités** :
  - Routage intelligent des requêtes
  - Load balancing entre instances
  - Gestion centralisée des politiques transversales

#### 3. **Service-Client** (Port 8088)
- **Rôle** : Gestion des entités Client
- **Technologie** : Spring Boot + Spring Data JPA
- **Responsabilités** :
  - CRUD operations sur les clients
  - Exposition d'APIs REST
  - Base de données H2 en mémoire

#### 4. **Service-Voiture** (Port 8089)
- **Rôle** : Gestion des entités Voiture avec liaison clients
- **Technologie** : Spring Boot + Spring Data JPA + OpenFeign
- **Responsabilités** :
  - CRUD operations sur les voitures
  - Communication inter-services via Feign
  - Liaison voitures-clients

## 🛠️ Technologies Utilisées

### Frameworks & Librairies
- **Java 17** - Langage de programmation
- **Spring Boot 4.0.0** - Framework principal
- **Spring Cloud 2025.1.0** - Orchestration de microservices
- **Spring Data JPA** - Accès aux données
- **Spring Cloud OpenFeign** - Communication inter-services
- **Spring Cloud Gateway** - Routage API
- **Netflix Eureka** - Découverte de services
- **H2 Database** - Base de données en mémoire
- **Lombok** - Réduction du code boilerplate

### Outils de Build
- **Maven** - Gestion des dépendances et build
- **Spring Boot Maven Plugin** - Plugin de build spécialisé

## 🚀 Installation et Exécution

### Prérequis
- Java 17 ou supérieur
- Maven 3.6+

### Ordre de Démarrage

#### 1. Démarrer le Serveur Eureka
```bash
cd TP_19/Eureka-Server
mvn spring-boot:run
```
**Vérification** : http://localhost:8761

#### 2. Démarrer le Service Client
```bash
cd TP_19/Client
mvn spring-boot:run
```
**Vérification** : Le service s'enregistre automatiquement dans Eureka

#### 3. Démarrer le Service Voiture
```bash
cd TP_19/Voiture
mvn spring-boot:run
```
**Vérification** : Le service s'enregistre dans Eureka et récupère les clients

#### 4. Démarrer la Passerelle API
```bash
cd TP_19/GateWay
mvn spring-boot:run
```
**Vérification** : http://localhost:8888

## 📚 APIs Disponibles

### Via la Passerelle API (Port 8888)

#### Clients
- `GET /clients` - Liste de tous les clients
- `GET /client/{id}` - Client spécifique par ID

#### Voitures
- `GET /voitures` - Liste de toutes les voitures avec détails clients

### Services Directs

#### Service Client (Port 8088)
- `GET /clients` - Liste des clients
- `GET /client/{id}` - Client par ID

#### Service Voiture (Port 8089)
- `GET /voitures` - Liste des voitures avec clients
- `GET /voiture/{id}` - Voiture spécifique par ID

## 🔧 Configuration

### Ports des Services
- **Eureka Server** : 8761
- **API Gateway** : 8888
- **Service Client** : 8088
- **Service Voiture** : 8089

### Base de Données
- **Type** : H2 en mémoire
- **Console H2** : http://localhost:8080/h2-console (pour chaque service)
- **JDBC URL** : `jdbc:h2:mem:testdb`
- **Username** : `sa`
- **Password** : (vide)

### Découverte de Services
- **Serveur Eureka** : http://localhost:8761/eureka/
- **Enregistrement automatique** : Activé pour tous les services
- **Noms de services** :
  - `SERVICE-CLIENT`
  - `SERVICE-VOITURE`
  - `Gateway`

## 🧪 Tests et Validation

### Compilation
```bash
# Pour chaque service
mvn clean compile
```

### Tests Unitaires
```bash
# Pour chaque service
mvn test
```

### Données de Test
Au démarrage, le système initialise automatiquement :
- **3 clients** : Rabab SELIMANI, Amal RAMI, Samir SAFI
- **3 voitures** : Toyota Corolla, Renault Megane, Peugeot 301

## 📁 Structure du Projet

```
TP_19/
├── Eureka-Server/                 # Serveur de découverte
│   ├── src/main/java/com/example/Eureka_Server/
│   │   └── EurekaServerApplication.java
│   ├── src/main/resources/application.properties
│   └── pom.xml
├── GateWay/                       # Passerelle API
│   ├── src/main/java/com/example/GateWay/
│   │   └── GateWayApplication.java
│   ├── src/main/resources/
│   │   ├── application.properties
│   │   └── application.yml        # Routes de la passerelle
│   └── pom.xml
├── Client/                        # Service Client
│   ├── src/main/java/com/example/Client/
│   │   ├── ClientApplication.java
│   │   ├── controllers/ClientController.java
│   │   ├── entities/Client.java
│   │   └── repositories/ClientRepository.java
│   ├── src/main/resources/application.properties
│   └── pom.xml
└── Voiture/                       # Service Voiture
    ├── src/main/java/com/example/Voiture/
    │   ├── VoitureApplication.java
    │   ├── controllers/VoitureController.java
    │   ├── entities/Voiture.java
    │   ├── models/Client.java
    │   ├── repositories/VoitureRepository.java
    │   └── services/ClientService.java
    ├── src/main/resources/application.properties
    └── pom.xml
```

## 🔄 Flux de Communication

1. **Client HTTP** → **API Gateway** (port 8888)
2. **API Gateway** → **Eureka Server** (découverte des services)
3. **API Gateway** → **Service approprié** (Client ou Voiture)
4. **Service Voiture** → **Service Client** (via Feign pour récupérer les détails clients)

## 👤 Auteur
**Goaichi Mouad** - Étudiant EMSI
- Email : goaichi.mouad@emsi.ma
- Organisation : École Marocaine des Sciences de l'Ingénieur (EMSI)
- GitHub : [https://github.com/Mouad2027](https://github.com/Mouad2027)

## 📝 Notes Techniques

- **Communication inter-services** : OpenFeign pour les appels synchrones
- **Découverte de services** : Eureka pour l'enregistrement et la découverte dynamiques
- **Routage API** : Spring Cloud Gateway avec load balancing automatique
- **Base de données** : H2 en mémoire (données temporaires, recréées à chaque redémarrage)
- **Configuration centralisée** : Properties par service avec valeurs par défaut

## 🎯 Fonctionnalités Démontrées

- ✅ Architecture de microservices complète
- ✅ Découverte de services avec Eureka
- ✅ Communication inter-services avec Feign
- ✅ Routage API avec Gateway
- ✅ Persistance de données avec JPA
- ✅ Load balancing automatique
- ✅ Configuration et déploiement indépendants</content>
<parameter name="filePath">c:\Users\bilal\Documents\EMSI 5\Architecture des composants\tps\TP_19\README.md