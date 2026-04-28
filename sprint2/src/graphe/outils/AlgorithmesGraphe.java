package graphe.outils;

import graphe.modele.IGraphe;
import graphe.modele.IEntite;
import graphe.modele.NatureRelation;
import graphe.modele.RelationEntrante;

import java.util.HashSet;
import java.util.Set;

public final class AlgorithmesGraphe {

    /**
     * Retourne les entités qui dépendent directement de la cible
     * via une seule arête de dépendance statique.
     * La relation CONTIENT n'est pas prise en compte.
     */
    public static Set<IEntite> dependantsDirects(IGraphe graphe, IEntite cible) {
        Set<IEntite> resultat = new HashSet<>();

        // On parcourt toutes les relations qui arrivent sur la cible
        for (RelationEntrante re : graphe.relationsEntrantes(cible)) {
            // On garde uniquement les dépendances statiques de la cible (tout sauf CONTIENT)
            if (re.nature().estDependanceStatique()) {
                resultat.add(re.source());
            }
        }
        return resultat;
    }

    /**
     * Retourne les dépendants directs de la cible, puis remonte par contenance :
     * - à travers les types contenants éventuels ;
     * - jusqu'au premier paquetage rencontré, inclus ;
     * - sans jamais remonter au-delà de ce premier paquetage ;
     * - sans erreur si aucun paquetage englobant n'existe.
     */
    public static Set<IEntite> dependantsElargis(IGraphe graphe, IEntite cible) {
        Set<IEntite> resultat = new HashSet<>();

        // On part des dépendants directs
        Set<IEntite> directs = dependantsDirects(graphe, cible);
        resultat.addAll(directs);

        // Pour chaque dépendant direct, on remonte la hiérarchie de contenance
        for (IEntite dependant : directs) {
            remonterParContenance(graphe, dependant, resultat);
        }
        return resultat;
    }

    /**
     * methode d'aide qui permet de remonter toute la hierarchie:
     *
     */
    private static void remonterParContenance(IGraphe graphe, IEntite entite, Set<IEntite> resultat) {
        //on cherche qui contient cette entité
        // Si l'entité courante est déjà un package, on ne cherche pas ses parents
        if (!entite.estType()) {
            return;
        }

        for (RelationEntrante re : graphe.relationsEntrantes(entite)) {
            if (re.nature() == NatureRelation.CONTIENT) {
                IEntite contenant = re.source();
                resultat.add(contenant);

                // Si c'est un type (classe/interface) on continue à remonter
                // Si c'est un paquetage on s'arrête (on ne remonte pas plus haut)
                // On continue de remonter si et seulement si ce qu'on vient de trouver
                // est encore un type (classeouinterface)
                // Si c'est un package, on s'arrête après l'avoir ajouté
                if (contenant.estType()) {
                    remonterParContenance(graphe, contenant, resultat);
                }
            }
        }
    }
}