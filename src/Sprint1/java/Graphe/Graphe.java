package Graphe;

import java.util.List;

/**
 * Interface (liste/matrice)de graphe.
 */
public interface Graphe {
    void ajouterSommet(String sommet);
    void ajouterArete(String source, String destination, String label);
    boolean contientSommet(String sommet);
    List<Arete> getVoisins(String sommet);
}