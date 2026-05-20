package iut.sae;


import enumeration.Direction;
import enumeration.Mode;
import exception.DifferentAxisException;
import exception.InvalideParameterException;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static enumeration.Direction.*;

public abstract class Coordinate {

    public abstract Point to2DCoordinate();

    /**
     * Direction donnée renvoie vers la methode de déplacement
     * @param mode mode flat ou pointy
     * @param direction une direction
     * @return coordonnées
     */
    public Coordinate toDir(Mode mode, Direction direction) {
        if (mode.equals(Mode.FLAT)) {
            return switch (direction) {
                case NO -> NO(mode);
                case N  -> N(mode);
                case NE -> NE(mode);
                case SE -> SE(mode);
                case S  -> S(mode);
                case SO -> SO(mode);
                case E, O -> throw new InvalideParameterException(
                        "La direction " + direction + " n'est pas acceptée en mode FLAT");
            };
        } else {
            return switch (direction) {
                case NO -> NO(mode);
                case NE -> NE(mode);
                case E  -> E(mode);
                case SE -> SE(mode);
                case SO -> SO(mode);
                case O  -> O(mode);
                case N, S -> throw new InvalideParameterException(
                        "La direction " + direction + " n'est pas acceptée en mode POINTY");
            };
        }
    }

    /**
     * Obtenir les voisins d'une case de la grille
     * @param mode mode flat ou pointy
     * @return liste de coordonnées
     */
    public List<Coordinate> getNeighbors(Mode mode){
        List<Coordinate> neighbors = new ArrayList<>();
        if(mode.equals(Mode.FLAT)){
            neighbors.add(this.toDir(mode,Direction.NO));
            neighbors.add(this.toDir(mode,Direction.N));
            neighbors.add(this.toDir(mode,Direction.NE));
            neighbors.add(this.toDir(mode,Direction.SO));
            neighbors.add(this.toDir(mode,Direction.S));
            neighbors.add(this.toDir(mode,Direction.SE));
        }else{
            neighbors.add(this.toDir(mode,Direction.O));
            neighbors.add(this.toDir(mode,Direction.E));
            neighbors.add(this.toDir(mode,Direction.NE));
            neighbors.add(this.toDir(mode,Direction.NO));
            neighbors.add(this.toDir(mode,Direction.SO));
            neighbors.add(this.toDir(mode,Direction.SE));
        }
        return neighbors;
    }

    /**
     * Liste des coordonnées séparant la piece du point d'arrivée
     * @param mode mode flat ou pointy
     * @param to coordonnées d'arrivée
     * @return liste de coordonnées
     * @throws DifferentAxisException exception
     */
    public List<Coordinate> between(Mode mode, Coordinate to) throws DifferentAxisException {

        List<Direction> directions = (mode == Mode.FLAT)
                ? List.of(Direction.NO, Direction.N, Direction.NE,
                Direction.SE, Direction.S, Direction.SO)
                : List.of(Direction.NO, Direction.NE, Direction.E,
                Direction.SE, Direction.SO, Direction.O);

        for (Direction dir : directions) {
            List<Coordinate> path = new ArrayList<>();
            Coordinate current = this.toDir(mode, dir);

            for (int i = 0; i < 20; i++) {
                if (current.equals(to)) {
                    return path;
                }
                path.add(current);
                current = current.toDir(mode, dir);
            }
        }

        throw new DifferentAxisException(
                "Les coordonnées " + this + " et " + to + " ne sont pas sur le même axe."
        );
    }

    public abstract Coordinate NO(Mode mode);
    public abstract Coordinate NE(Mode mode);
    public abstract Coordinate E(Mode mode);
    public abstract Coordinate O(Mode mode);
    public abstract Coordinate N(Mode mode);
    public abstract Coordinate S(Mode mode);
    public abstract Coordinate SO(Mode mode);
    public abstract Coordinate SE(Mode mode);


}
