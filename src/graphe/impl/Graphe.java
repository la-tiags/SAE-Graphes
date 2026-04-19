package graphe.impl;

import graphe.modele.*;
import java.util.*;

public class Graphe implements IGraphe {

    private final Set<IEntite> entites = new HashSet<>();
    private final Map<IEntite, Set<RelationSortante>> sortantes = new HashMap<>();
    private final Map<IEntite, Set<RelationEntrante>> entrantes = new HashMap<>();

    @Override
    public boolean ajouterEntite(IEntite entite) {
        return entites.add(entite);
    }

    @Override
    public boolean ajouterRelation(IEntite source, IEntite cible, NatureRelation nature) {
        ajouterEntite(source);
        ajouterEntite(cible);

        sortantes.putIfAbsent(source, new HashSet<>());
        entrantes.putIfAbsent(cible, new HashSet<>());

        boolean ajoutee = sortantes.get(source).add(new RelationSortante(cible, nature));
        entrantes.get(cible).add(new RelationEntrante(source, nature));

        return ajoutee;
    }

    @Override
    public Set<IEntite> entites() {
        return Collections.unmodifiableSet(entites);
    }

    @Override
    public Set<RelationSortante> relationsSortantes(IEntite source) {
        return Collections.unmodifiableSet(
                sortantes.getOrDefault(source, new HashSet<>())
        );
    }

    @Override
    public Set<RelationEntrante> relationsEntrantes(IEntite cible) {
        return Collections.unmodifiableSet(
                entrantes.getOrDefault(cible, new HashSet<>())
        );
    }
}