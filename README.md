# TP14 - Cryptage, CSRF et CORS

## Objectif

Mettre en place une application Spring Boot securisee avec Spring Security pour illustrer:

- le cryptage des mots de passe avec BCrypt;
- la protection CSRF sur les formulaires web;
- la configuration CORS pour autoriser un frontend de confiance.

## Technologies

- Java 17
- Spring Boot 3.3.0
- Spring Web
- Spring Security
- Thymeleaf
- Maven

## Structure du projet

```text
src/main/java/ma/fstg/security
├── Tp14CsrfCorsApplication.java
├── config/SecurityConfig.java
├── service/TransferService.java
└── web
    ├── ApiController.java
    └── HomeController.java

src/main/resources
├── application.properties
├── application.properties.example
├── static/css/app.css
└── templates/
```

## Installation

Cloner le repository puis installer les dependances Maven:

```bash
mvn clean install
```

## Execution

```bash
mvn spring-boot:run
```

L'application demarre sur:

```text
http://localhost:8080
```

## Comptes de test

Les mots de passe sont encodes avec BCrypt au demarrage.

| Username | Password | Roles |
| --- | --- | --- |
| admin | 1234 | ADMIN, USER |
| user | 1111 | USER |

## Endpoints

| Methode | URL | Acces | Description |
| --- | --- | --- | --- |
| GET | `/` | Public | Page d'accueil |
| GET | `/login` | Public | Formulaire de connexion |
| GET | `/transfer` | Authentifie | Formulaire protege par CSRF |
| POST | `/transfer` | Authentifie + CSRF token | Soumission du formulaire |
| GET | `/api/profile` | Authentifie | API REST compatible CORS |
| GET | `/admin/status` | ADMIN | Test d'autorisation admin |
| POST | `/logout` | Authentifie + CSRF token | Deconnexion |

## Configuration CORS

La configuration autorise les appels API depuis:

```text
http://localhost:3000
```

Les headers autorises sont:

```text
Authorization, Content-Type, X-CSRF-TOKEN
```

## Captures d'ecran

Les captures peuvent etre ajoutees apres lancement local depuis `/login` et `/transfer`.

## Verification

```bash
mvn clean test
```
