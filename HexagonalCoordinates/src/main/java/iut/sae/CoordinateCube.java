package iut.sae;

import enumeration.Mode;

import java.awt.*;*

public class CoordinateCube extends Coordinate {
    private int q;
    private int r;
    private int s;

    public CoordinateCube(int q, int r, int s) {
        this.q = q;
        this.r = r;
        this.s = s;
    }

    public int getQ() {
        return q;
    }

    public int getR() {
        return r;
    }

    public int getS() {
        return s;
    }


    @Override
    public Point to2DCoordinate() {
        int col = getQ()-getS()+9;
        int row = this.getQ() + 5;
        return new Point(row,col);
    }

    @Override
    public Coordinate NO(Mode mode) {
        Coordinate co = (mode.equals(Mode.FLAT))?;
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
