# RDVSystem Backend

RDVSystem est un système complet de prise de rendez-vous développé avec **Java 21** et **Spring Boot 3.x**. Il intègre des contraintes métiers strictes, une gestion avancée de la concurrence (verrous pessimistes et optimistes), un système d'audit/reporting automatique via AOP, ainsi qu'une documentation interactive Swagger sécurisée par JWT.

---

## Prérequis

Avant de commencer, assurez-vous d'avoir installé sur votre machine :
* **Java Development Kit (JDK) 21**
* **Apache Maven 3.9+** (ou utilisez le wrapper `./mvnw` inclus)
* **PostgreSQL 15+**

---

##  Configuration Initiale

### 1. Base de données PostgreSQL
Créez une base de données sur votre instance PostgreSQL:

### 2. Configuration du projet (`application-dev.yml`)
Ouvrez le fichier `src/main/resources/application-dev.yml` et ajustez les accès à votre base de données ou directement dans un fichie `.env`:
```properties

server:
    port: ${SERVER_PORT:8081}
    servlet:
        context-path: ${SERVER_CONTEXT_PATH:/api/dev}

spring:
    datasource:
        driver-class-name: org.postgresql.Driver
        url: jdbc:postgresql://${DB_HOST:votre_host}:${DB_PORT:votre_port}/${DB_NAME:votre_base_de_donnée}
        username: ${DB_USERNAME:votre_utilisateur}
        password: ${DB_PASSWORD:votre_mot_de_passe}

jpa:
    hibernate:
        ddl-auto: validate

jwt:
    secret: ${JWT_SECRET:votre_secret}
```

---

## Lancer l'Application

Pour démarrer le serveur de développement Spring Boot, exécutez la commande suivante à la racine du projet :

```bash
mvn clean package
mvn spring-boot:run
```

Une fois l'application démarrée, les scripts de migration **Flyway** s'exécutent automatiquement pour :
1. Structurer les tables dans le respect de la casse (`"T_User"`, `"T_Service"`, `"T_Rdv"`, `"T_Rdv_Clients"`,`"T_PlageHoraire"`).
2. Insérer les données de base (5 services et 8 plages horaires de 08h à 16h).

Le serveur sera accessible par défaut sur : **`http://localhost:8081`** (ou `8080` selon votre configuration).

---

## Exécuter les Tests

Le projet est couvert par deux types de tests : les tests unitaires isolés (rapides) et les tests d'intégration transactionnels (validation du contexte Spring et de la base de données).

### 1. Lancer l'intégralité des tests
Pour exécuter tous les tests unitaires et d'intégration en une seule fois :
```bash
mvn test
```

### 2. Lancer un test spécifique
Pour cibler uniquement les tests unitaires de la logique métier (Rendez-vous) :
```bash
mvn test -Dtest=RdvServiceImplTest
```

Pour cibler uniquement le test d'intégration transactionnel (vérification du Rollback) :
```bash
mvn test -Dtest=RdvTransactionIntegrationTest
```

---

## Documentation de l'API (Swagger / OpenAPI)

La documentation de l'API est générée de manière dynamique et interactive.

* **URL de l'interface graphique** : `http://localhost:8081/api/dev/swagger-ui/index.html`

### Comment tester les routes sécurisées dans Swagger :

1. **Démarrez l'application** et rendez-vous sur l'URL Swagger ci-dessus.
2. **Créez d'abord un utilisateur** en déroulant le contrôleur d'inscription (`POST /api/dev/auth/register` ou votre route dédiée). Dans le corps de la requête (`RegisterRequest`), spécifiez le rôle souhaité parmi les trois rôles applicatifs valides :
    * `ROLE_CLIENT` (ex: pour tester la création de RDV)
    * `ROLE_RESPONSABLE` (ex: pour valider les affectations de plages horaires)
    * `ROLE_ADMIN` (ex: pour accéder aux données du tableau de bord de Reporting)
3. **Générez votre jeton d'accès** en effectuant une requête de connexion (`POST /api/dev/auth/login`) avec les identifiants (email/mot de passe) de l'utilisateur créé.
4. **Copiez la valeur du jeton (`token`)** présente dans la réponse JSON obtenue.
5. **Cliquez sur le bouton Authorize** tout en haut à droite de la page Swagger UI.
6. **Collez votre jeton** dans le champ de saisie (le préfixe `Bearer` est géré et injecté automatiquement) et cliquez sur **Authorize**.
7. **Toutes les routes protégées** (CRUD Rendez-vous, Reporting, etc.) afficheront désormais un cadenas fermé et seront prêtes à être testées dans la limite des droits accordés au rôle choisi.

---

## Structure de la base de données & Concurrence
* **`T_reporting`** : Cette table enregistre automatiquement le statut (`SUCCESS`/`FAILURE`) et la description de chaque étape de persistance grâce à la programmation orientée aspect (AOP). Même si une transaction métier échoue et est annulée, le log d'échec est conservé.
* **Verrouillage Optimiste** : Géré via le champ `version` sur les entités modifiables pour empêcher les écrasements de données simultanés.
* **Verrouillage Pessimiste** : Géré via `@Lock(LockModeType.PESSIMISTIC_WRITE)` lors de l'allocation d'une plage horaire à un responsable pour bloquer les doublons au millième de seconde près.






