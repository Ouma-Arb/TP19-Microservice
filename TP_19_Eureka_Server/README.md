# TP_19_Eureka_Server

Ce projet est un serveur Eureka (discovery server) basé sur Spring Boot et Spring Cloud.

Résumé
- Application: TP_19_Eureka_Server
- Port par défaut: 8761 (voir `src/main/resources/application.properties`)
- Technologie: Spring Boot 4, Spring Cloud (version 2025.1.0), Java 21

Prérequis
- Java 21 (JDK)
- Maven ou utilisation du wrapper fourni (`mvnw.cmd` sur Windows)
- Une connexion internet pour télécharger les dépendances lors du premier build

Fichiers importants
- `src/main/java/com/example/tp_19_eureka_server/Tp19EurekaServerApplication.java` : point d'entrée (annoté `@EnableEurekaServer`).
- `src/main/resources/application.properties` : configuration (port et options Eureka).

Configuration par défaut (extrait de `application.properties`)
```
spring.application.name=TP_19_Eureka_Server
server.port=8761
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
```
- `register-with-eureka=false` et `fetch-registry=false` indiquent que ce service agit comme serveur Eureka autonome (il ne s'enregistre pas lui-même).

Construire et lancer (Windows PowerShell)
- Utiliser le wrapper Maven fourni (recommandé) :

```powershell
# Construire
.\mvnw.cmd -DskipTests package

# Lancer via le plugin Spring Boot
.\mvnw.cmd spring-boot:run
```

- Ou exécuter le jar après packaging :

```powershell
.\mvnw.cmd -DskipTests package
java -jar target\TP_19_Eureka_Server-0.0.1-SNAPSHOT.jar
```

Si vous avez Maven installé globalement, remplacez `.\mvnw.cmd` par `mvn`.

Tester l'application
- Ouvrez un navigateur et allez sur : http://localhost:8761
- Vous devriez voir le tableau de bord Eureka (page d'administration) montrant les instances enregistrées.

Exécuter les tests
```powershell
.\mvnw.cmd test
```

Personnaliser la configuration
- Pour changer le port, modifiez `server.port` dans `src/main/resources/application.properties`.
- Pour activer l'enregistrement des clients (si vous voulez que le serveur s'enregistre dans un cluster Eureka), ajustez `eureka.client.register-with-eureka` et `eureka.client.fetch-registry` selon vos besoins et fournissez la configuration nécessaire.

Dépannage rapide
- Erreur "UnsupportedClassVersionError" : vérifiez que votre `java -version` est bien la version 21.
- Erreurs de dépendances : effacez le dossier `.m2/repository` (ou laissez Maven retélécharger), puis relancez le build.
- Port déjà utilisé : changez `server.port` ou trouvez le processus qui écoute sur 8761.

Configuration des routes via Eureka (pour clients Gateway)
Si vous utilisez Spring Cloud Gateway avec ce serveur Eureka, vous pouvez configurer des routes dynamiques en utilisant un bean `RouteLocator`. Exemple :

```java
@Bean
public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
    return builder.routes()
        .route(r -> r.path("/voitures/**").uri("lb://SERVICE-VOITURE"))
        .build();
}
```

- `lb://SERVICE-VOITURE` : utilise le load balancer avec le nom du service enregistré dans Eureka
- Cette configuration permet de router automatiquement les requêtes vers les instances disponibles du service

Prochaines étapes suggérées
- Ajouter un README en anglais si nécessaire.
- Ajouter des profils Spring (`application-dev.properties`) pour des environnements différents.
- Documenter la configuration des clients Eureka qui doivent se connecter à ce serveur.



