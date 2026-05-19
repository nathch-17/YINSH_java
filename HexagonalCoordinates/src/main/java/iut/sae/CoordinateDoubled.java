package iut.sae;

import enumeration.Mode;

import java.awt.*;

public class CoordinateDoubled extends Coordinate{
    private int y;
    private int x;

    public CoordinateDoubled(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public Point to2DCoordinate() {
        return new Point(x,y);
    }

    @Override
    public Coordinate NO(Mode mode) {
        return null;
    }

    @Override
    public Coordinate NE(Mode mode) {
        return null;
    }

    @Override
    public Coordinate E(Mode mode) {
        return null;
    }

    @Override
    public Coordinate O(Mode mode) {
        return null;
    }

    @Override
    public Coordinate N(Mode mode) {
        return null;
    }

    @Override
    public Coordinate S(Mode mode) {
        return null;
    }

    @Override
    public Coordinate SO(Mode mode) {
        return null;
    }

    @Override
    public Coordinate SE(Mode mode) {
        return null;
    }
}
