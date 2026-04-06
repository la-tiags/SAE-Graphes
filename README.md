# SAE 2.02 Exploration Algorithmique d'un problème

## Thème : Graphes de dépendances (2026)

### Équipe de projet
* **Amira KARMADI** (Groupe 109)
* **Nathan FIVEL** (Groupe 109)
* **Tiago JOAQUIM** (Groupe 109)

> **Note importante :** En raison de problèmes techniques avec son compte GitHub, certains commits identifiés au nom de **Tiago JOAQUIM** ont été réalisés par **Amira KARMADI**.

---

## Synthèse du Sprint 1 : Représentation des graphes

L'objectif de ce premier sprint était de mettre en place les structures de données fondamentales pour représenter des graphes orientés et étiquetés, permettant de modéliser des dépendances entre entités (paquetages, classes, interfaces).

### Fonctionnalités implémentées

1. **Interface `Graphe`** :
   - Définit les méthodes essentielles : `ajouterSommet`, `ajouterArete`, `contientSommet` et `getVoisins`.

2. **Représentation par Liste d'Adjacence (`GrapheListe`)** :
   - Utilise une `Map<String, List<Arete>>`.
   - Efficace en termes d'espace pour les graphes peu denses.

3. **Représentation par Matrice d'Adjacence (`GrapheMatrice`)** :
   - Utilise un tableau à deux dimensions `String[][]` pour stocker les étiquettes.
   - Accès rapide en $O(1)$ pour vérifier l'existence d'une arête.
   - Gère une taille maximale définie à la construction.

4. **Tests Unitaires (JUnit 5)** :
   - Deux classes de tests (`GrapheListeTest` et `GrapheMatriceTest`) vérifiant le comportement de chaque méthode.
   - Validation de la création automatique des sommets lors de l'ajout d'une arête.
   - Vérification de l'orientation des arêtes et de la gestion des étiquettes (labels).

### Structure du projet
Le projet suit désormais la structure standard Maven :
- `src/main/java/Graphe` : Classes d'implémentation du graphe.
- `src/test/java/Tests` : Classes de tests JUnit.
- `pom.xml` : Configuration des dépendances et du build.
