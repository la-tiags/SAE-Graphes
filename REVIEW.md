# Rapport de revue du Sprint 1

Ce document analyse l'implémentation du Sprint 1 et propose des axes d'amélioration.

## Respect des consignes du Sprint 1
- **Équipe de projet** : OK (3 étudiants du groupe 109).
- **Structures de données** : OK (Liste d'adjacence et Matrice d'adjacence).
- **Graphes orientés** : OK.
- **Étiquettes optionnelles** : OK.
- **Sommets sous forme de String** : OK.
- **Tests JUnit** : OK (2 tests par méthode non triviale).

## Points d'analyse et d'amélioration

### Architecture et Design
1. **Encapsulation** :
   - Dans `GrapheMatrice`, `matrice` est déclaré comme un `String[][]`. L'interface `Graphe` renvoie des objets `Arete`. C'est une bonne approche pour assurer l'abstraction. Cependant, l'utilisation de `""` comme label par défaut dans la matrice pour signifier une arête sans étiquette est astucieuse mais pourrait être clarifiée.
   - Les champs dans les classes de graphes sont privés (`private`), ce qui est correct.

2. **Évolutivité** :
   - L'utilisation de l'interface `Graphe` permet d'interchanger les implémentations facilement, ce qui est un excellent point.

### Améliorations possibles (Sémantique et Robustesse)
1. **Gestion des Sommets et Labels** :
   - Il n'y a pas de vérification de `null` pour les sommets. Un appel à `ajouterSommet(null)` pourrait entraîner des comportements imprévus (`NullPointerException`).
   - L'étiquette `""` pour une arête sans label dans `GrapheMatrice` est une convention interne. Il serait plus robuste d'utiliser une valeur spéciale ou une structure d'objet si le graphe devient complexe.

2. **GrapheMatrice** :
   - La taille maximale du graphe est fixe. Pour plus de souplesse, on pourrait implémenter un redimensionnement dynamique de la matrice lorsque la capacité est atteinte.

3. **Documentation** :
   - La Javadoc est présente mais succincte. Pourrait être enrichie sur les conditions d'erreurs (par exemple : que se passe-t-il si on ajoute une arête sur des sommets inexistants ? Réponse : ils sont créés, ce qui est documenté, bravo !).

4. **Tests** :
   - Les tests actuels couvrent bien les fonctionnalités. On pourrait ajouter des cas aux limites (graphe vide, ajout multiple de la même arête, etc.).
   - Dans `GrapheListeTest.java`, les imports JUnit 5 étaient déjà présents mais ne fonctionnaient pas par manque de configuration du build (`pom.xml`). C'est désormais corrigé.

## Conclusion
Le travail fourni pour le Sprint 1 est de grande qualité et respecte l'ensemble des contraintes techniques et organisationnelles demandées. La séparation des préoccupations via l'interface `Graphe` est particulièrement pertinente.
