package org.example.model.actions;

import iut.sae.Coordinate;

import java.util.Set;
public class RemoveLine extends Action {
    private Set<Coordinate> line ;
    private Coordinate ring ;

    /**
     * Constructeur d'une ligne à retirer
     * @param line coordonnées de la ligne
     * @param ring coordonnées de l'anneau
     */
    public RemoveLine(Set<Coordinate> line , Coordinate ring) {
        this.line = line ;
        this.ring = ring ;
    }

    /**
     * Obtenir une ligne
     * @return coordonnées
     */
    public Set<Coordinate> getLine() {
        return line;
    }

    /**
     * Définir une ligne
     * @param line une ligne
     */
    public void setLine(Set<Coordinate> line) {
        this.line = line;
    }

    /**
     * Obtenir un anneau
     * @return ses coordonnées
     */
    public Coordinate getRing() {
        return ring;
    }

    /**
     * Définir un anneau
     * @param ring coordonnées d'un anneau
     */
    public void setRing(Coordinate ring) {
        this.ring = ring;
    }
}
