# TP Jenkins Pipeline

Depot de l'exercice **Jenkins Pipeline** de Najim Badr Eddine.

## Contenu

- `Jenkinsfile` : pipeline declaratif Jenkins en cinq etapes.
- `maven/` : calculatrice Java et tests JUnit 5.
- `RAPPORT.md` : objectif, etapes et verification.
- `captures/` : captures a ajouter depuis une execution reelle de Jenkins.

## Lancer localement

```bash
cd maven
mvn -B clean verify
java -jar target/calculator.jar
```

Le pipeline utilise l'agent Jenkins pour Linux avec `mvn` et `java` disponibles dans son `PATH`. Il archive le JAR et publie les resultats de tests JUnit.

## Jenkins

Creer un job **Pipeline**, choisir **Pipeline script from SCM**, connecter ce depot Git et laisser `Jenkinsfile` comme chemin du script. Lancer le job, puis enregistrer les captures des etapes et de la console dans `captures/`.


## Ngrok et webhook GitHub

Pour declencher ce job depuis un push, Jenkins doit etre accessible sur le port 8080. Installer ngrok, configurer son propre jeton localement (`ngrok config add-authtoken <VOTRE_TOKEN_NGROK>`), puis lancer `ngrok http 8080`. Ne mettez jamais le jeton ni l'URL temporaire dans le depot.

Dans GitHub, ouvrir **Settings > Webhooks > Add webhook** et utiliser `https://<URL_NGROK>/github-webhook/` comme Payload URL, `application/json` comme Content type, et l'evenement **Just the push event**. Garder la verification SSL active. Dans Jenkins, installer le plugin **GitHub** et activer **GitHub hook trigger for GITScm polling** dans les declencheurs du job Pipeline. Verifier la livraison recente cote GitHub et le journal Jenkins.
