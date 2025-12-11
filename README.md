# Java File OS Explorer

Ce projet est une simulation d'un explorateur de fichiers en Java. Il permet de naviguer dans une structure de fichiers virtuelle et d'effectuer des opérations de base via une interface en ligne de commande.

## Fonctionnalités

L'application supporte les commandes suivantes :

- **ls** : Liste le contenu du répertoire courant.
- **cd <chemin>** : Change le répertoire courant vers le chemin spécifié.
- **mkdir <nom>** : Crée un nouveau dossier avec le nom spécifié.
- **touch <nom>** : Crée un nouveau fichier avec le nom spécifié.

## Architecture du Projet

Le projet est structuré selon une approche modulaire :

- **src/com/esiea/pootd2/**
    - **ExplorerApp.java** : Point d'entrée de l'application.
    - **commands/** : Implémentation du pattern Command pour chaque action (`ListCommand`, `ChangeDirectoryCommand`, etc.).
    - **controllers/** : Gestion de la logique de l'explorateur (`ExplorerController`).
    - **interfaces/** : Gestion de l'interaction utilisateur (`TextInterface`).
    - **models/** : Représentation des fichiers et dossiers (`FileInode`, `FolderInode`).
    - **parsers/** : Analyse des entrées utilisateur (`CommandParser`).

## Comment lancer le projet

1. Compilez le projet.
2. Exécutez la classe `ExplorerApp`.
3. Entrez les commandes dans l'interface textuelle.

## Produced by
- MANON-MAZA Noann
- MUZARD Thomas
