package iut.sae;

import enumeration.Mode;
import exception.InvalideParameterException;

import iut.sae.Coordinate;
import iut.sae.Point;
import java.util.Objects;


public class CoordinateDoubled extends Coordinate {
    private int y;
    private int x;

    public CoordinateDoubled(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /**
     * Convertie des coordonnées 3D en 2D
     * @return un point
     */
    @Override
    public Point to2DCoordinate() {
        return new Point(x,y);
    }

    @Override
    public Coordinate NO(Mode mode) {
        if (mode.equals(Mode.FLAT)) return new CoordinateDoubled(x, y - 2);
        return new CoordinateDoubled(x - 1, y - 1);
    }

    @Override
    public Coordinate NE(Mode mode) {
        return new CoordinateDoubled(x-1,y+1);
    }

    @Override
    public Coordinate E(Mode mode) {
        if(mode.equals(Mode.FLAT)) throw new InvalideParameterException("Le mode :"+mode+"n'est pas accepté");
        return new CoordinateDoubled(x,y+2);
    }

    @Override
    public Coordinate O(Mode mode) {
        if(mode.equals(Mode.FLAT)) throw new InvalideParameterException("Le mode :"+mode+"n'est pas accepté");
        return new CoordinateDoubled(x,y-2);
    }

    @Override
    public Coordinate N(Mode mode) {
        if (mode.equals(Mode.POINTY))
            throw new InvalideParameterException("Le mode :"+mode+"n'est pas accepté");
        return new CoordinateDoubled(x - 1, y - 1);
    }

    @Override
    public Coordinate S(Mode mode) {
        if (mode.equals(Mode.POINTY))
            throw new InvalideParameterException("Le mode :"+mode+"n'est pas accepté");
        return new CoordinateDoubled(x + 1, y + 1);
    }

    @Override
    public Coordinate SO(Mode mode) {
        return new CoordinateDoubled(x+1,y-1);
    }

    @Override
    public Coordinate SE(Mode mode) {
        if (mode.equals(Mode.FLAT)) return new CoordinateDoubled(x, y + 2);
        return new CoordinateDoubled(x + 1, y + 1);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        CoordinateDoubled that = (CoordinateDoubled) object;
        return x == that.x && y == that.y;
    }

    public int hashCode() {
        return Objects.hash(x,y);
    }
}
