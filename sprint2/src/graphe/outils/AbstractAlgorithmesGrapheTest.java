package graphe.outils;

import graphe.modele.IGraphe;
import graphe.modele.IEntite;
import graphe.modele.NatureRelation;
import graphe.impl.Entite;
import graphe.impl.TypeEntite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public abstract class AbstractAlgorithmesGrapheTest {

    protected IGraphe graphe;
    protected abstract IGraphe creerGrapheVide();

    @BeforeEach
    void setUp() {
        String diagramme = """
            @startuml
            package "chenille" {
               class Chenille
               interface IAnneau
               Chenille o-- IAnneau
               IAnneau <|-- anneaux.Anneau
               package anneaux {
                 class Anneau
                 class Tete
                 Anneau <|-- Tete
               }
               package ihm {
                  class Appli
                  class Frame
                  Appli .> Chenille : <<create>>
                  Appli .> chenille.anneaux.Tete : <<create>>
                  Appli o-- Frame
               }
            }
            @enduml
            """;
        graphe = creerGrapheVide();
        ImporteurPlantUml.charger(diagramme, graphe);
    }

    @Test
    void test1_appli_depend_de_chenille() {
        Set<String> res = noms(AlgorithmesGraphe.dependantsElargis(graphe, e("chenille.Chenille")));
        assertTrue(res.contains("chenille.ihm.Appli"));
    }

    @Test
    void test2_package_ihm_est_inclus() {
        Set<String> res = noms(AlgorithmesGraphe.dependantsElargis(graphe, e("chenille.Chenille")));
        assertTrue(res.contains("chenille.ihm"));
    }

    @Test
    void test3_frame_est_exclue() {
        Set<String> res = noms(AlgorithmesGraphe.dependantsElargis(graphe, e("chenille.Chenille")));
        assertFalse(res.contains("chenille.ihm.Frame"), "Frame est une soeur, elle ne doit pas être incluse.");
    }

    @Test
    void test4_classe_c_inner_classe() {
        IEntite c = new Entite("chenille.ihm.C", TypeEntite.CLASS);
        graphe.ajouterEntite(c);
        graphe.ajouterRelation(c, e("chenille.ihm.Appli"), NatureRelation.CONTIENT);
        Set<String> res = noms(AlgorithmesGraphe.dependantsElargis(graphe, e("chenille.Chenille")));
        assertTrue(res.contains("chenille.ihm.C"));
    }

    @Test
    void test5_pas_de_remontee_racine() {
        Set<String> res = noms(AlgorithmesGraphe.dependantsElargis(graphe, e("chenille.Chenille")));
        assertFalse(res.contains("chenille"), "On ne doit pas remonter jusqu'au package racine.");
    }

    protected IEntite e(String nom) {
        return graphe.entites().stream()
                .filter(x -> x.nom().equals(nom))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Entité introuvable : " + nom));
    }

    protected Set<String> noms(Set<IEntite> s) {
        return s.stream().map(IEntite::nom).collect(Collectors.toCollection(TreeSet::new));
    }
}