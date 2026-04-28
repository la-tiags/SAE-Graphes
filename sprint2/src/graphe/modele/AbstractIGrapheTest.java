package graphe.modele;

import graphe.impl.Entite;
import graphe.impl.TypeEntite;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public abstract class AbstractIGrapheTest {

    protected abstract IGraphe creerGrapheVide();

    protected IEntite entite(String nom, TypeEntite type) {
        return new Entite(nom, type);
    }

    @Test
    void egalite_des_entites() {
        assertTrue(entite("A", TypeEntite.CLASS).equals(entite("A", TypeEntite.CLASS)));
        assertTrue(entite("A", TypeEntite.CLASS).equals(entite("A", TypeEntite.INTERFACE)));
        assertFalse(entite("A", TypeEntite.CLASS).equals(entite("B", TypeEntite.CLASS)));
    }

    @Test
    void ajouterEntite_nouvelle_entite_retourne_true() {
        IGraphe g = creerGrapheVide();
        IEntite a = entite("A", TypeEntite.CLASS);
        assertTrue(g.ajouterEntite(a));
    }

    @Test
    void ajouterEntite_entite_deja_presente_retourne_false() {
        IGraphe g = creerGrapheVide();
        IEntite a1 = entite("A", TypeEntite.CLASS);
        assertTrue(g.ajouterEntite(a1));
        IEntite a2 = entite("A", TypeEntite.INTERFACE);
        assertFalse(g.ajouterEntite(a2));
    }

    @Test
    void ajouterEntite_meme_entite_deux_fois_retourne_false_la_deuxieme_fois() {
        IGraphe g = creerGrapheVide();
        IEntite a = entite("A", TypeEntite.CLASS);
        assertTrue(g.ajouterEntite(a));
        assertFalse(g.ajouterEntite(a));
    }

    @Test
    void entites_contient_les_entites_ajoutees() {
        IGraphe g = creerGrapheVide();
        IEntite a = entite("A", TypeEntite.CLASS);
        IEntite b = entite("B", TypeEntite.INTERFACE);
        g.ajouterEntite(a);
        g.ajouterEntite(b);
        assertEquals(Set.of(a, b), g.entites());
    }

    @Test
    void ajouterRelation_ajoute_automatiquement_les_entites_absentes() {
        IGraphe g = creerGrapheVide();
        IEntite a = entite("A", TypeEntite.CLASS);
        IEntite b = entite("B", TypeEntite.CLASS);
        assertTrue(g.ajouterRelation(a, b, NatureRelation.DEPEND_DE));
        assertTrue(g.entites().contains(a));
        assertTrue(g.entites().contains(b));
    }

    @Test
    void ajouterRelation_cree_une_sortante_et_une_entrante_coherentes() {
        IGraphe g = creerGrapheVide();
        IEntite a = entite("A", TypeEntite.CLASS);
        IEntite b = entite("B", TypeEntite.CLASS);
        g.ajouterRelation(a, b, NatureRelation.CREE);

        assertEquals(Set.of(new RelationSortante(b, NatureRelation.CREE)), g.relationsSortantes(a));
        assertEquals(Set.of(new RelationEntrante(a, NatureRelation.CREE)), g.relationsEntrantes(b));
    }

    @Test
    void ajouterRelation_en_double_ne_duplique_pas_la_relation() {
        IGraphe g = creerGrapheVide();
        IEntite a = entite("A", TypeEntite.CLASS);
        IEntite b = entite("B", TypeEntite.CLASS);
        assertTrue(g.ajouterRelation(a, b, NatureRelation.DEPEND_DE));
        assertFalse(g.ajouterRelation(a, b, NatureRelation.DEPEND_DE));
        assertEquals(1, g.relationsSortantes(a).size());
    }

    @Test
    void plusieurs_relations_de_natures_differentes_vers_la_meme_cible_sont_distinctes() {
        IGraphe g = creerGrapheVide();
        IEntite a = entite("A", TypeEntite.CLASS);
        IEntite b = entite("B", TypeEntite.CLASS);
        g.ajouterRelation(a, b, NatureRelation.DEPEND_DE);
        g.ajouterRelation(a, b, NatureRelation.CREE);
        assertEquals(2, g.relationsSortantes(a).size());
    }
}