package Tests;

import Graphe.GrapheMatrice;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GrapheMatriceTest {
/**ensemble de test de toutes les methodes de la matrice*/
    @Test
    public void testAjoutArete() {
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterArete("A", "B", "create");
        assertTrue(g.existeArete("A", "B"));
    }

    @Test
    public void testSommetInexistant() {
        GrapheMatrice g = new GrapheMatrice(10);
        assertFalse(g.existeArete("X", "Y"));
    }

    @Test
    public void testPasArete() {
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterSommet("A");
        g.ajouterSommet("B");
        assertFalse(g.existeArete("A", "B"));
    }

    @Test
    public void testGetLabel() {
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterArete("A", "B", "create");
        assertEquals("create", g.getLabel("A", "B"));
    }

    @Test
    public void testGetLabelSommetsInexistants() {
        // Sommets inconnus -> pas d'arête -> null
        GrapheMatrice g = new GrapheMatrice(10);
        assertNull(g.getLabel("X", "Y"));
    }

    @Test
    public void testAretesSansLabel() {
        // Arête existante mais sans label -> "" stocké, getVoisins retourne null dans Arete
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterArete("A", "B", null);
        assertTrue(g.existeArete("A", "B"));
        assertNull(g.getVoisins("A").get(0).getLabel());
    }

    @Test
    public void testAreteOrientee() {
        // A -> B n'implique pas B -> A
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterArete("A", "B", "use");
        assertFalse(g.existeArete("B", "A"));
    }

    @Test
    public void testContientSommet() {
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterSommet("X");
        assertTrue(g.contientSommet("X"));
        assertFalse(g.contientSommet("Y"));
    }

    @Test
    public void testTailleMax() {
        GrapheMatrice g = new GrapheMatrice(2);
        g.ajouterSommet("A");
        g.ajouterSommet("B");
        assertThrows(IllegalStateException.class, () -> g.ajouterSommet("C"));
    }
}