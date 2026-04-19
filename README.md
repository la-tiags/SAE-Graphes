# SAE 2.02 - Graphes de dépendances

## Équipe - Groupe 109

| Nom           | Rôle                                                     |
| ------------- | -------------------------------------------------------- |
| Amira Karmadi | Implémentation des classes principales + logique globale |
| Nathan Fivel  | Diagramme UML + mise en place des tests JUnit            |
| Tiago Joaquim | Rédaction du README + interface `Graphe`                 |

> *Note : certains commits associés à Tiago ont été réalisés par Amira à cause d’un problème technique GitHub.*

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

## Arborescence

![Arborescence](./github/images/arborescence.png)

Les dossiers inutiles tels que les fichiers de l'IDE n'ont pas été étendu.

## Diagramme UML

![Diagramme UML](./github/images/DiagUML.svg)
