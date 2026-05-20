package iut.sae;

import enumeration.Mode;
import exception.InvalideParameterException;
import java.awt.*;
import java.util.Objects;

public class CoordinateCube extends Coordinate {
    private int q;
    private int r;
    private int s;

    public CoordinateCube(int q, int r, int s) {
        if(q+r+s != 0)throw new IllegalArgumentException("coordonnées invalide dans le systeme");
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


    /**
     * Convertie des coordonnées 3D en 2D
     * @return un point
     */
    @Override
    public Point to2DCoordinate() {
        int col = getQ()-getS()+9;
        int row = this.getR() + 5;
        return new Point(row,col);
    }

    @Override
    public Coordinate NO(Mode mode) {
        return (mode.equals(Mode.FLAT))?new CoordinateCube(q-1,r,s+1):new CoordinateCube(q,r-1,s+1);
    }

    @Override
    public Coordinate NE(Mode mode) {
        return new CoordinateCube(q+1,r-1,s);
    }

    @Override
    public Coordinate E(Mode mode) {
        if(mode.equals(Mode.FLAT)) throw new InvalideParameterException("Le mode :"+mode+"n'est pas accepté");
        return new CoordinateCube(q+1,r,s-1);
    }

    @Override
    public Coordinate O(Mode mode) {
        if(mode.equals(Mode.FLAT)) throw new InvalideParameterException("Le mode :"+mode+"n'est pas accepté");
        return new CoordinateCube(q-1,r,s+1);
    }

    @Override
    public Coordinate N(Mode mode) {
        if(mode.equals(Mode.POINTY)) throw new InvalideParameterException("Le mode :"+mode+"n'est pas accepté");
        return new CoordinateCube(q,r-1,s+1);
    }

    @Override
    public Coordinate S(Mode mode) {
        if(mode.equals(Mode.POINTY)) throw new InvalideParameterException("Le mode :"+mode+"n'est pas accepté");
        return new CoordinateCube(q,r+1,s-1);
    }

    @Override
    public Coordinate SO(Mode mode) {
        return new CoordinateCube(q-1,r+1,s);
    }

    @Override
    public Coordinate SE(Mode mode) {
        return (mode.equals(Mode.FLAT))?new CoordinateCube(q+1,r,s-1):new CoordinateCube(q,r+1,s-1);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CoordinateCube other)) return false;
        return this.q == other.q && this.r == other.r && this.s == other.s;
    }

    @Override
    public int hashCode() {
        return Objects.hash(q, r, s);
    }
}
