package Graphe;

/**
 * Représente une arête orientée dans un graphe.
 * Une arête relie un sommet source à un sommet destination, avec une étiquette optionnelle (elle peut être null).
 */
public class Arete {
    private final String destination;//sommet destination
    private final String label; //tiquette de l'arête

    public Arete(String destination, String label) {//constructeur d'arête
        this.destination = destination;
        this.label = label;
    }

    public String getDestination() {//geteur du sommet destination
        return destination;
    }

    @Override
    public String toString() {
        return "-> " + destination + (label != null ? " [" + label + "]" : "");
    }
    public String getLabel() {//geteur du nom
        return label;
    }
}