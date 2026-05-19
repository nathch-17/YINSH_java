package sae;

import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import org.junit.Test;

import static org.junit.Assert.*;



public class CoordinateTest {

    CoordinateCube origin = new CoordinateCube(0,0,0);



    @Test
    public void NE() {
        Coordinate c = origin.NE(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    public void e() {
        Coordinate c = origin.E(Mode.POINTY);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    public void o() {
        Coordinate c = origin.O(Mode.POINTY);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    public void n() {
        Coordinate c = origin.N(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    public void s() {
        Coordinate c = origin.S(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    public void SO() {
        Coordinate c = origin.SO(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    public void SE() {
        Coordinate c = origin.SE(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }



}