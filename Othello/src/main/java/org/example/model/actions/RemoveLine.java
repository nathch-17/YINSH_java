package org.example.model.actions;

import iut.sae.Coordinate;

import java.util.Set;
public class RemoveLine extends Action {
    private Set<Coordinate> line ;
    private Coordinate ring ;

    /**
     * constructeur d'un ligne à retiré
     * @param line
     * @param ring
     */
    public RemoveLine(Set<Coordinate> line , Coordinate ring) {
        this.line = line ;
        this.ring = ring ;
    }

    /**
     * obtenir une ligne
     * @return
     */
    public Set<Coordinate> getLine() {
        return line;
    }

    /**
     * definir un ligne
     * @param line
     */
    public void setLine(Set<Coordinate> line) {
        this.line = line;
    }

    /**
     * obtenir un anneau
     * @return
     */
    public Coordinate getRing() {
        return ring;
    }

    /**
     * definir un anneau
     * @param ring
     */
    public void setRing(Coordinate ring) {
        this.ring = ring;
    }
}
