import Graphe.GrapheListe;

public class Main {
    public static void main(String[] args) {

        GrapheListe g = new GrapheListe();

        g.ajouterArete("A", "B", "C"); //ajout d'arete
        g.ajouterArete("B", "D", "E");//ajout d'arete

        System.out.println(g.getVoisins("A"));// affiche les voisin du sommet A. Petit teste
    }
}