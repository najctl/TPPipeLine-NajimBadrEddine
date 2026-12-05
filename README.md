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

