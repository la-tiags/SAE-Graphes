package Tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import Graphe.GrapheListe;

public class GrapheListeTest {
    /**ensemble de test de toutes les methodes de la liste*/
    @Test
    public void testAjoutSommet() {
        GrapheListe g = new GrapheListe();
        g.ajouterSommet("A");
        assertTrue(g.contientSommet("A"));
    }

    @Test
    public void testSommetInexistant() {
        GrapheListe g = new GrapheListe();
        assertFalse(g.contientSommet("Z"));
    }

    @Test
    public void testAjoutAreteCreeSommets() {
        GrapheListe g = new GrapheListe();
        g.ajouterArete("A", "B", "use");
        // Les deux sommets doivent être créés automatiquement
        assertTrue(g.contientSommet("A"));
        assertTrue(g.contientSommet("B"));
    }

    @Test
    public void testAjoutArete() {
        GrapheListe g = new GrapheListe();
        g.ajouterArete("A", "B", "create");
        assertEquals(1, g.getVoisins("A").size());
    }

    @Test
    public void testLabelArete() {
        GrapheListe g = new GrapheListe();
        g.ajouterArete("A", "B", "create");
        assertEquals("create", g.getVoisins("A").get(0).getLabel());
    }

    @Test
    public void testAreteOrientee() {
        // A -> B n'implique pas B -> A
        GrapheListe g = new GrapheListe();
        g.ajouterArete("A", "B", "use");
        assertEquals(0, g.getVoisins("B").size());
    }

    @Test
    public void testAretesSansLabel() {
        GrapheListe g = new GrapheListe();
        g.ajouterArete("A", "B", null);
        assertEquals(1, g.getVoisins("A").size());
        assertNull(g.getVoisins("A").get(0).getLabel());
    }
}