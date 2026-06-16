# SAE Jeu YINSH - BUT Informatique

Ce projet a été réalisé dans le cadre d’une **SAE (Situation d'Apprentissage et d'Évaluation)** au cours de la première année de **BUT Informatique à l'IUT de Caen Normandie (IUT d'Ifs)**. 

L'objectif principal est de concevoir et développer une application JavaFX pour jouer au jeu de plateau abstrait **YINSH** (faisant partie du célèbre Projet GIPF). L'application implémente les règles complètes du jeu, intègre un système robuste de gestion de coordonnées hexagonales et propose un adversaire virtuel grâce à une **Intelligence Artificielle** paramétrable basée sur l'algorithme Minimax avec élagage Alpha-Bêta.

---

## Captures d'écran

Voici quelques captures d'écran du projet pour montrer l'interface et ses fonctionnalités principales :

*(Pensez à insérer vos propres captures dans un dossier `ReadmeImages` à la racine pour les afficher !)*

![Interface principale du jeu](ReadmeImages/Capture_Jeu.png) 

![Configuration et paramètres de l'IA](ReadmeImages/IA.png)

[![Regarder la vidéo de démonstration](ReadmeImages/Capture_Jeu.png)](https://github.com/GalaxyShadow99/sae2_2/raw/refs/heads/master/ReadmeImages/demo.webm)

> *Cliquez sur l'image ci-dessus pour ouvrir et lire la vidéo directement dans votre navigateur.*
> Petite démonstration des capactitées de notre application !
---

## Objectifs du Projet

- **Implémenter les règles complètes du jeu YINSH :** Phase de placement initial des anneaux, déplacements le long des axes de la grille, saut de pions avec inversion des couleurs, détection et suppression des lignes de 5 pions alignés, et retrait obligatoire d'un anneau.
- **Assurer une navigation et une interaction fluide :** Visualiser en temps réel les coups valides lorsqu'un anneau est sélectionné et réagir aux actions utilisateur de manière ergonomique.
- **Concevoir un moteur d'IA configurable :** Permettre le calcul automatique du meilleur coup via un algorithme Minimax optimisé (Alpha-Bêta) s'exécutant dans un thread séparé pour ne pas figer l'interface.
- **Offrir des outils d'édition et de personnalisation :** Personnalisation dynamique des couleurs du plateau, ajustement de l'épaisseur des bordures, affichage des coordonnées et mode d'édition manuelle du plateau de jeu.

---

## Technologies Utilisées

- **Langage de programmation :** Java 21 (architecture modulaire multi-modules).
- **Interface Graphique :** JavaFX 21 (gestion de l'interface via fichiers FXML et contrôleurs dédiés).
- **Stylisation :** CSS personnalisé pour JavaFX pour un rendu moderne et épuré.
- **Gestion de projet et build :** Maven (avec le plugin `javafx-maven-plugin`).

---

## Modes d'Interaction et Règles Spécifiques (Simulés & Gérés en Java)

L'interaction utilisateur s'appuie sur un design pattern "State / Mode" implémenté via la classe abstraite. Le comportement de la souris et du plateau s'adapte dynamiquement en fonction de la phase de jeu :

- **Mode Normal :**
  - Clic sur un anneau de sa couleur pour le sélectionner (l'anneau s'entoure en rouge).
  - Les cases cibles valides pour le déplacement s'entourent automatiquement en orange.
  - Clic sur une case orange pour déplacer l'anneau (les pions survolés changent de couleur).
- **Mode Retirer Ligne  :**
  - Dès qu'un alignement de 5 pions est détecté, le jeu passe automatiquement dans ce mode.
  - Le joueur doit sélectionner la ligne de pions alignés (qui passe en jaune), puis l'un de ses anneaux à retirer du plateau.
- **Mode Édition  :**
  - Activé via la case à cocher *Mode Édition*.
  - Permet de placer manuellement des pions ou des anneaux noirs/blancs (clic gauche) ou de supprimer n'importe quel élément du plateau (clic droit).

---

## Configuration & Optimisation de l'IA

L'Intelligence Artificielle s'appuie sur l'algorithme [MiniMax](https://en.wikipedia.org/wiki/Minimax) avec élagage Alpha-Bêta. L'interface propose un panneau de contrôle pour modifier en temps réel les poids de sa fonction d'évaluation :

* **Nombre d'anneaux :** Valeur cible de départ (5 par défaut).
* **Poids d'un anneau retiré (Victoire) :** Score accordé pour la victoire (100 000 par défaut).
* **Poids d'une quasi-ligne (Ligne de 4) :** Score accordé pour un alignement de 4 pions (50 par défaut).
* **Poids d'un anneau retiré (en cours de jeu) :** Gain pour chaque anneau retiré suite à un alignement (1 000 par défaut).
* **Poids d'un pion sur le plateau :** Gain pour chaque pion possédé (10 par défaut).

Une barre de progression estime la probabilité de victoire de l'IA en comparant dynamiquement le score d'évaluation actuel par rapport au score adverse.

---

## Structure du Code

- **Module `hexagonalCoordinate` :**
  - Coordinate.java : Classe de base pour manipuler les coordonnées du plateau hexagonal.
  - CoordinateCube.java : Implémentation du système tridimensionnel avec trois axes $q, r, s$ où $q+r+s = 0$.
  - CoordinateDoubled.java : Implémentation en coordonnées 2D doublées.
- **Module `application` :**
  - App.java : Point d'entrée de l'application JavaFX.
  - **`model/` :** Gère la logique interne (les règles de State.java, le plateau dans Model.java , les jetons et les fabriques de configurations).
  - **`AI/` :** Moteur d'évaluation avec MiniMax.java.
  - **`javafx/` :** Contrôleurs FXML de l'interface utilisateur, notamment MainController.java et la classe personnalisée HexSquare.java représentant chaque case.

---

## Installation et Lancement

Pour lancer l'application en local, assurez-vous d'avoir Java 21 (ou supérieur) et Maven installés, puis exécutez la commande suivante à la racine du projet `YINSH` :

```bash
cd YINSH
mvn compile
cd application
mvn javafx:run
```

---

## Équipe

Ce projet a été réalisé en collaboration par :
- *CONSTANTIN Thomas*
- *DUMENIL Gaëlig*
- *ERNAULT Kevin*
- *POIRIER Nolan*
