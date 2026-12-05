# TP Jenkins Pipeline

Dépôt de l’exercice **Jenkins Pipeline** de Najim Badr Eddine.

## Contenu

- `Jenkinsfile` : pipeline déclaratif en cinq étapes.
- `maven/` : calculatrice Java et tests JUnit 5.
- `RAPPORT.md` : objectif, étapes et vérification.
- `docs/screenshots/` : captures réelles des builds Jenkins.

## Compiler et lancer

```bash
cd maven
mvn -B clean verify
java -jar target/calculator.jar
```

## Jenkins et ngrok

Le job Jenkins utilise **Pipeline script from SCM** avec ce dépôt et `Jenkinsfile`. Un webhook GitHub sur les pushes pointe vers `/github-webhook/` à travers le tunnel ngrok. Le jeton ngrok est configuré localement et n’est pas enregistré dans Git. Pour refaire la configuration, utilisez `ngrok config add-authtoken <VOTRE_TOKEN_NGROK>`, puis `ngrok http 8080`.

## Captures de l’exécution Jenkins

Le build **#2** est réussi. Les cinq tests passent.

### Étapes du pipeline

![Checkout et premières étapes Jenkins](docs/screenshots/pipeline-stages.jpg)

![Build, tests, package et fin du pipeline](docs/screenshots/pipeline-stages-completion.jpg)

### Tests JUnit

![Les cinq tests passent dans Jenkins](docs/screenshots/pipeline-tests.jpg)

### Build terminé

![Build Jenkins réussi](docs/screenshots/pipeline-success.jpg)

### Console Jenkins

![Jenkins console finishes with SUCCESS](docs/screenshots/pipeline-console-success.jpg)
