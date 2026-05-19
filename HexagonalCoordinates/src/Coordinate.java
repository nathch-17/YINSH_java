import enumeration.Direction;
import enumeration.Mode;

import java.awt.*;
import java.security.InvalidParameterException;
import java.util.ArrayList;

public abstract class Coordinate {
    public Point to2DCoordinate(){

    }

    public Coordinate toDir(Mode mode, Direction direction){
        return switch (direction) {
            case NO -> NO(mode);
            case N  -> N(mode);
            case NE -> NE(mode);
            case E  -> E(mode);
            case SE -> SE(mode);
            case S  -> S(mode);
            case SO -> SO(mode);
            case O  -> O(mode);
        };
    }

    public List<Coordinate> getNeighbors(Mode mode){
        List<Coordinate> neighbors = new ArrayList<>();
        for (Direction dir : Direction.values()) {
            try {
                neighbors.add(toDir(mode, dir));
            } catch (InvalidParameterException ignored) {
                // direction incompatible avec ce mode (ex : N en POINTY)
            }
        }
        return neighbors;
    }

    public List<Coordinate> between(Mode mode,Coordinate to){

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
