# API Plats et Utilisateurs

Ce projet est une API RESTful développée en Java/Jakarta EE. Il s'agit d'un microservice chargé de la gestion des plats proposés par une entreprise de livraison de repas et de ses abonnés inscrits. 
Ce service est destiné à être consommé par d'autres composants de l'architecture, notamment le composant **Menus** et l'**IHM**.

## Stack Technique

* **Langage :** Java 11+
* **Framework :** Jakarta EE 9.1 (JAX-RS pour l'API REST, JSON-B pour la sérialisation)
* **Base de données :** MariaDB (Pilote JDBC org.mariadb.jdbc)
* **Outil de build :** Maven
* **Serveur d'application :** GlassFish / Payara

## Architecture Microservices

Ce composant s'intègre dans une architecture plus globale :
* **Plats & Utilisateurs (Ce service) :** Port `3003`
* **Menus :** Port `3004`
* **Commandes :** Port `3005`

## Prérequis et Installation

1. **Cloner le projet** et s'assurer d'avoir Maven installé.
2. **Base de données :**
   * Une instance MariaDB doit être en cours d'exécution.
   * Créer la base de données et les tables `plat` et `utilisateur`.
   * **Jeu d'essai requis :** Insérer exactement **8 plats** et **4 utilisateurs** pour le bon fonctionnement des tests inter-services.
3. **Configuration de la connexion :**
   * Créer (ou vérifier) le fichier `src/main/resources/db.properties`.
   * Ajouter les informations de connexion suivantes :
     ```properties
     db.url=jdbc:mariadb://localhost:3306/nom_de_la_base
     db.user=ton_utilisateur
     db.password=ton_mot_de_passe
     ```
4. **Configuration du Serveur (Important) :**
   * Le serveur d'application (GlassFish/Payara) doit impérativement être configuré pour écouter sur le port **3003** (modification du `http-listener-1` via l'interface d'administration).

## Compilation et Déploiement

Pour compiler le projet et générer l'archive `.war` :

```bash
mvn clean package
