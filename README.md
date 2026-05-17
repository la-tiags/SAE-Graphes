# SAE 2.02 - Graphes de dépendances

## Équipe - Groupe 109

| Nom           | Rôle                                                     |
| ------------- | -------------------------------------------------------- |
| Amira Karmadi | Implémentation des classes principales + logique globale |
| Nathan Fivel  | Diagramme UML + mise en place des tests JUnit            |
| Tiago Joaquim | Rédaction du README + interface `Graphe`                 |

> *Note : certains commits associés à Tiago ont été réalisés par Amira à cause d’un problème technique GitHub.*

---
## Ce qui marche
- Sprint 1 : GrapheListe et GrapheMatrice passent tous leurs tests JUnit
- Sprint Final : Graphe.java passe tous les tests de AbstractIGrapheTest
- Sprint Final : AlgorithmesGraphe passe tous les tests de AbstractAlgorithmesGrapheTest

## Ce qui ne marche pas
- Rien à signaler
---

## Sprint 1 - Représentation des graphes

L’objectif de ce premier sprint était de mettre en place des structures permettant de représenter un **graphe orienté et étiqueté**, utilisé ici pour modéliser des dépendances entre classes ou paquetages.

---

## Ce qu’on a implémenté

* Une interface `Graphe` définissant les méthodes communes
* `GrapheListe` : représentation par **liste d’adjacence** (`HashMap`)
* `GrapheMatrice` : représentation par **matrice d’adjacence** (`String[][]`)
* Une classe `Arete` représentant une arête avec :

  * une destination
  * un label optionnel (`"create"`, `"use"`, etc.)
* Des tests JUnit pour valider le comportement

---

## Tests

Les tests couvrent notamment :

* L’ajout de sommets et d’arêtes
* Le respect de l’orientation (A → B ≠ B → A)
* La récupération des labels
* La gestion des arêtes sans label (`null`)
* Les erreurs (sommets inexistants, taille max atteinte pour la matrice)

---

## Difficultés rencontrées

La principale difficulté a été la gestion des **prédécesseurs** d’un sommet.

En effet :

* Dans une **liste d’adjacence**, seules les arêtes sortantes sont stockées
* Dans une **matrice**, il faut parcourir une colonne entière

Dans les deux cas, cela oblige à parcourir tout le graphe pour retrouver les sommets entrants, ce qui n’est pas optimal.

---

## Ce dont on est fiers

On est particulièrement satisfaits de l’utilisation de l’**interface `Graphe`**, qui permet de manipuler les deux implémentations de manière interchangeable.

Cela rend le code :

* plus propre
* plus modulable
* prêt pour les prochains sprints

---

## Sprint Final — Graphes de dépendances

### Ce qu'on a fait

La majorité des fichiers de ce sprint ont été fournis par l'enseignant (`ImporteurPlantUml`, `ExportPlantUml`, `AbstractIGrapheTest`, `AbstractAlgorithmesGrapheTest`, etc.). Notre travail a consisté à implémenter les deux fichiers manquants qui constituent le cœur du projet :

- `Graphe.java` : implémentation de l'interface `IGraphe`. Les sommets sont des `IEntite` (classes, interfaces, paquetages) et les relations ont une nature (`CONTIENT`, `CREE`, `DEPEND_DE`, `SOUS_TYPE_DE`, `AGREGE`)
- `AlgorithmesGraphe.java` : deux algorithmes permettant de répondre à des questions sur le graphe — qui dépend directement d'une entité, et qui en dépend en remontant jusqu'au premier paquetage englobant

### Difficultés rencontrées

La première difficulté a été la **prise en main du projet fourni** — comprendre le rôle de chaque fichier et comment ils s'articulent entre eux n'était pas immédiat, d'autant que la majorité du code était déjà écrit.

Côté **organisation Git**, on a rencontré des conflits lors des pushs qui ont nécessité un `push forced` pour les résoudre.

Pour `Graphe.java`, la difficulté principale était l'utilisation de `HashSet` à la place d'`ArrayList`. En utilisant une `ArrayList` au départ, on obtenait des doublons dans les entités car `ArrayList` n'empêche pas les éléments répétés. Il a aussi fallu penser à stocker les relations dans les **deux sens** (sortantes et entrantes) pour pouvoir répondre efficacement aux deux types de questions, et retourner des vues **non modifiables** avec `Collections.unmodifiableSet` — ce que les tests vérifient explicitement.

<<<<<<< HEAD
Pour `AlgorithmesGraphe.java`, la logique de `dependantsElargis` nécessitait une méthode privée auxiliaire `remonterParContenance` pour gérer la récursion, continuer à remonter si le contenant est un type, s'arrêter dès qu'on atteint un paquetage.
=======
Pour `AlgorithmesGraphe.java`, la logique de `dependantsElargis` nécessitait une méthode privée auxiliaire `remonterParContenance` pour gérer la récursion;  continuer à remonter si le contenant est un type, s'arrêter dès qu'on atteint un paquetage.
>>>>>>> 283432de99d22f2a22985bec3fe537f7aaba56b8


### Ce dont on est fiers

D'avoir compris comment s'articule l'ensemble du projet : comment `ImporteurPlantUml` construit le graphe depuis un fichier `.puml`, comment l'interface `IGraphe` rend les algorithmes génériques, et comment tout s'emboîte pour répondre à de vraies questions sur un diagramme d'architecture Java.

---

## Arborescence

![Arborescence](./github/images/arborescence.png)

Les dossiers inutiles tels que les fichiers de l'IDE n'ont pas été étendu.

---

## Diagramme UML

![Diagramme UML](./github/images/DiagUML.svg)
