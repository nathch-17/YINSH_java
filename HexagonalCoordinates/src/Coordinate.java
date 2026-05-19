import enumeration.Direction;
import enumeration.Mode;

import java.awt.*;

public abstract class Coordinate {
    public Point to2DCoordinate(){}

    public Coordinate toDir(Mode mode, Direction direction){

    }

    public List<Coordinate> getNeighbors(Mode mode){

    }

    public List<Coordinate> between(Mode mode){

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
