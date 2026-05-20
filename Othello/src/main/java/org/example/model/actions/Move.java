package org.example.model.actions;

import iut.sae.Coordinate;

public class Move extends Action {

    private Coordinate from ;
    private Coordinate to;

    /**
     * constructeur d'un mouvement
     * @param from
     * @param to
     */
    public Move(Coordinate from , Coordinate to) {
        this.from = from ;
        this.to = to ;
    }

    public Coordinate getFrom() {
        return from;
    }

    public void setFrom(Coordinate from) {
        this.from = from;
    }

    public Coordinate getTo() {
        return to;
    }

    public void setTo(Coordinate to) {
        this.to = to;
    }
}
