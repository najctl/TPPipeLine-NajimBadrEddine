# Rapport - Jenkins Pipeline

## Objectif

Ce TP automatise les etapes de validation et de livraison d'une petite application Java avec un pipeline declaratif Jenkins.

## Application

Le projet Maven contient une calculatrice avec quatre operations et cinq tests JUnit 5, dont un test qui verifie le rejet d'une division par zero.

## Etapes du pipeline

1. **Checkout** recupere le commit du depot configure dans le job Jenkins.
2. **Build** nettoie puis compile les sources Java.
3. **Test** execute les tests et publie les rapports JUnit dans Jenkins.
4. **Package** produit le JAR executable et l'archive comme artefact Jenkins.
5. **Run** lance le JAR et affiche les resultats de la calculatrice dans la console.

## Verification locale

Depuis le dossier `maven`, executer `mvn -B clean verify`, puis `java -jar target/calculator.jar`. Le job Jenkins doit pointer vers ce depot et utiliser son fichier `Jenkinsfile` a la racine.

## Resultat

Le pipeline est configure pour s'arreter au premier echec et publier le rapport de tests meme si l'etape de test echoue. Les captures d'une execution Jenkins reelle seront ajoutees dans `captures/` apres l'execution du job.

## Declenchement par webhook

Pour une execution automatique, exposer temporairement Jenkins avec `ngrok http 8080` apres avoir enregistre son propre jeton ngrok localement. Ajouter dans **GitHub > Settings > Webhooks** l'URL `https://<URL_NGROK>/github-webhook/`, le type `application/json` et l'evenement push. Installer le plugin Jenkins **GitHub** et activer le declencheur GitHub hook du job. Ne jamais committer de jeton ou d'URL temporaire.
