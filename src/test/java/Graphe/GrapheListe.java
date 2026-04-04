package Graphe;

import java.util.*;

/**
 * Représentation d'un graphe par liste d'adjacence.
 * Pour chaque sommet, on stocke la liste de ses arêtes sortantes.
 * Avantage : économe en mémoire si le graphe est peu dense.
 */
public class GrapheListe implements Graphe {

    // Associe à chaque sommet (String) la liste de ses arêtes sortantes
    private Map<String, List<Arete>> graphe;

    public GrapheListe() {
        graphe = new HashMap<>();
    }

    /**
     * Ajoute un sommet s'il n'existe pas déjà.
     */
    public void ajouterSommet(String sommet) {
        graphe.putIfAbsent(sommet, new ArrayList<>());
    }

    /**
     * Ajoute une arête orientée de source vers destination.
     * Crée automatiquement les sommets s'ils n'existent pas.
     * Le label peut être null si l'arête n'a pas d'étiquette.
     */
    public void ajouterArete(String source, String destination, String label) {
        ajouterSommet(source);
        ajouterSommet(destination);
        graphe.get(source).add(new Arete(destination, label));
    }

    /**
     * Retourne la liste des arêtes sortantes d'un sommet.
     * Retourne une liste vide si le sommet est inconnu.
     */
    public List<Arete> getVoisins(String sommet) {
        return graphe.getOrDefault(sommet, new ArrayList<>());
    }

    public boolean contientSommet(String sommet) {
        return graphe.containsKey(sommet);
    }
}