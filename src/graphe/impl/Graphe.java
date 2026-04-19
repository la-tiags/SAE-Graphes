package graphe.impl;

import graphe.modele.*;
import java.util.*;

public class Graphe implements IGraphe {

    private final Set<IEntite> entites = new HashSet<>();
    //Liste de tous les sommets; on utilise ici un HashSet car on ne veut pas de doublon: une entité doiT apparaître qu'une fois
    private final Map<IEntite, Set<RelationSortante>> sortantes = new HashMap<>();
    //Pour chaque entité (sommet), on stock ses relations SORTANTES
    private final Map<IEntite, Set<RelationEntrante>> entrantes = new HashMap<>();
    //Pour chaque entité (sommet), on stock ses relations ENTRANTES
    @Override
    public boolean ajouterEntite(IEntite entite) {
        return entites.add(entite);
        //Ajoute un nouveau sommet et retourne si c'est un nouveau ou non
    }

    @Override
    public boolean ajouterRelation(IEntite source, IEntite cible, NatureRelation nature) {
        ajouterEntite(source);
        ajouterEntite(cible);

        sortantes.putIfAbsent(source, new HashSet<>());
        entrantes.putIfAbsent(cible, new HashSet<>());
        //on créer une liste vide si il y en a pas déjà une: on créer leur relation

        boolean ajoutee = sortantes.get(source).add(new RelationSortante(cible, nature));
        entrantes.get(cible).add(new RelationEntrante(source, nature));
        //on ajoute la relation mais dans les deux sens
        return ajoutee;
    }

    @Override
    public Set<IEntite> entites() {
        return Collections.unmodifiableSet(entites);
        // Retourne toutes les entités en lecture seule sous forme de liste
    }

    @Override
    public Set<RelationSortante> relationsSortantes(IEntite source) {
        return Collections.unmodifiableSet(
                sortantes.getOrDefault(source, new HashSet<>())
                //Retourne les relations sortantes d'une entité sous forme de liste, retourne un bool si l'entité est connue
        );
    }

    @Override
    public Set<RelationEntrante> relationsEntrantes(IEntite cible) {
        return Collections.unmodifiableSet(
                entrantes.getOrDefault(cible, new HashSet<>())
                //Retourne les relations entrantes d'une entité sous forme de liste, retourne un bool si l'entité est connue
        );
    }
}