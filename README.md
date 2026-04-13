# forbidden_Desert

## Introduction : 
Ce projet est une implémentation simplifiée du jeu **Désert Interdit** en Java.  
Le but du jeu est de survivre dans un désert hostile, récupérer les différentes pièces d’une machine et atteindre la zone de décollage avant d’être submergé par le sable ou de mourir de soif.

Le jeu repose sur une logique de stratégie et de coopération entre les joueurs.

---

## Conception : 
Le projet est conçu selon une architecture **MVC (Modèle - Vue - Contrôleur)** :

- **Modèle** : gère toute la logique du jeu (terrain, tempête, sable, conditions de victoire/défaite)
- **Vue** : interface graphique réalisée avec Swing
- **Contrôleur** : gère les interactions utilisateur (clavier, actions des joueurs)

Le code est structuré avec plusieurs classes représentant les éléments du jeu :
- Joueur
- Case
- Modele
- Controleur
- Vue

Des énumérations sont utilisées pour organiser les types (Zone, Direction, Piece, Role).

---

## Diagramme de classe : 
+-------------------+
|       Jeu         |
+-------------------+
| main()            |
+-------------------+
          |
          v
+-------------------+         +-------------------+         +-------------------+
|     Modele        |<>------>|       Case        |<>------>|       Zone        |
+-------------------+         +-------------------+         +-------------------+
| Case[][] terrain  |         | lig, col          |         | neutre            |
| double tempete    |         | sable             |         | oeil              |
| List listeners    |         | exploree          |         | crash             |
| Map pièces        |         | Piece piece       |         | decollage         |
+-------------------+         | boolean mirage    |         | oasis             |
| getCase()         |         +-------------------+         | tunnel            |
| tempeteSouffle()  |
| vagueChaleur()    |
| estPerdu()        |
| estGagne()        |
+-------------------+

          |
          |
          v

+-------------------+
|      Joueur       |
+-------------------+
| int x, y          |
| int eau           |
| List inventaire   |
| Role role         |
+-------------------+
| seDeplacer()      |
| explorer()        |
| creuser()         |
| ramasserPiece()   |
| perdreEau()       |
+-------------------+
          |
          v
+-------------------+
|     Piece         |
+-------------------+
| MOTEUR            |
| HELICE            |
| GOUVERNAIL        |
| CAPTEUR           |
+-------------------+

          |
          v
+-------------------+
|   Controleur      |
+-------------------+
| int joueurCourant |
| int actions       |
+-------------------+
| keyPressed()      |
| finTour()         |
| actionsTempete()  |
+-------------------+

          |
          v
+-------------------+
|       Vue         |
+-------------------+
| JFrame            |
| List joueurs      |
| DessinPanel       |
+-------------------+
| paintComponent()  |
+-------------------+

          |
          v
+-------------------+
|     Direction     |
+-------------------+
| haut              |
| bas               |
| gauche            |
| droite            |
+-------------------+

+-------------------+
|       Role        |
+-------------------+
| NORMAL            |
| ARCHEOLOGUE       |
| EXPLORATEUR       |
+-------------------+

---

## Programmatin entre binome : 
Le projet a été réalisé en binôme avec une répartition des tâches :

- Implémentation du modèle et de la logique du jeu
- Développement de l’interface graphique
- Gestion des interactions (contrôleur)
- Tests et corrections

La collaboration s’est faite avec des échanges réguliers pour assurer la cohérence du projet.

---

## Tets : 
Plusieurs tests ont été réalisés :

- Vérification des déplacements des joueurs
- Test des actions (creuser, explorer, ramasser)
- Simulation des tempêtes
- Vérification des conditions de victoire et de défaite

Des tests manuels ont permis de valider le bon fonctionnement global du jeu.

---

## Problemes rencontrés : 
Plusieurs difficultés ont été rencontrées :

- Gestion des déplacements dans la grille
- Mise en place de la tempête et du déplacement de l’œil
- Synchronisation entre modèle, vue et contrôleur
- Mise à jour de l’interface graphique
- Gestion des événements aléatoires

Ces problèmes ont été résolus progressivement avec des tests et des corrections.

---

## Cnonclusion : 
Ce projet a permis de mettre en pratique la programmation orientée objet en Java ainsi que l’architecture MVC.

Il pourrait être amélioré avec :
- Une meilleure interface graphique
- Un système de sauvegarde
- Plus de rôles et fonctionnalités

Ce projet constitue une bonne base pour un jeu plus complet.