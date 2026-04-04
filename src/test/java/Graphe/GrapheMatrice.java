package Graphe;

import java.util.*;

/**
 * Représentation d'un graphe par matrice d'adjacence.
 * matrice[i][j] contient le label de l'arête de i vers j,
 * ou null s'il n'y a pas d'arête.
 * Avantage : vérifier si une arête existe est instantané (O(1)).
 * Inconvénient : occupe tailleMax² de mémoire même si peu d'arêtes.
 */
public class GrapheMatrice implements Graphe {

    private List<String> sommets;  // liste ordonnée des sommets (leur index = leur position dans la matrice)
    private String[][] matrice;    // matrice[i][j] = label de l'arête i->j, null si pas d'arête
    private int tailleMax;

    public GrapheMatrice(int tailleMax) {
        this.tailleMax = tailleMax;
        sommets = new ArrayList<>();
        matrice = new String[tailleMax][tailleMax]; // tout est null par défaut
    }

    /**
     * Ajoute un sommet s'il n'existe pas déjà.
     * Lève une exception si on dépasse la taille maximale.
     */
    public void ajouterSommet(String sommet) {
        if (!sommets.contains(sommet)) {
            if (sommets.size() >= tailleMax) {
                throw new IllegalStateException("Taille maximale atteinte : " + tailleMax);
            }
            sommets.add(sommet);
        }
    }

    // Retourne l'index d'un sommet dans la liste, ou -1 s'il est absent
    private int indexOf(String sommet) {
        return sommets.indexOf(sommet);
    }

    /**
     * Ajoute une arête orientée de source vers destination.
     * Si le label est null, on stocke "" pour distinguer
     * "arête sans label" de "pas d'arête du tout" (qui reste null).
     */
    public void ajouterArete(String source, String destination, String label) {
        ajouterSommet(source);
        ajouterSommet(destination);
        int i = indexOf(source);
        int j = indexOf(destination);
        matrice[i][j] = (label != null) ? label : "";
    }

    /**
     * Retourne true s'il existe une arête de source vers destination.
     */
    public boolean existeArete(String source, String destination) {
        int i = indexOf(source);
        int j = indexOf(destination);
        if (i == -1 || j == -1) return false;
        return matrice[i][j] != null;
    }

    /**
     * Retourne le label de l'arête source->destination.
     * Retourne null si l'arête n'existe pas.
     * Retourne "" si l'arête existe mais sans label.
     */
    public String getLabel(String source, String destination) {
        int i = indexOf(source);
        int j = indexOf(destination);
        if (i == -1 || j == -1) return null;
        return matrice[i][j]; // null = pas d'arête, "" = arête sans label
    }

    public boolean contientSommet(String sommet) {
        return sommets.contains(sommet);
    }

    /**
     * Retourne la liste des arêtes sortantes d'un sommet,
     * pour être compatible avec l'interface Graphe.
     */
    public List<Arete> getVoisins(String sommet) {
        List<Arete> voisins = new ArrayList<>();
        int i = indexOf(sommet);
        if (i == -1) return voisins;
        for (int j = 0; j < sommets.size(); j++) {
            if (matrice[i][j] != null) {
                // On remet null si le label était "" (arête sans étiquette)
                String label = matrice[i][j].isEmpty() ? null : matrice[i][j];
                voisins.add(new Arete(sommets.get(j), label));
            }
        }
        return voisins;
    }
}