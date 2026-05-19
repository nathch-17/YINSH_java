package sae;

import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


class CoordinateTest {

    CoordinateCube origin = new CoordinateCube(0,0,0);



    @Test
    void NE() {
        Coordinate c = origin.NE(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    void e() {
        Coordinate c = origin.E(Mode.POINTY);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    void o() {
        Coordinate c = origin.O(Mode.POINTY);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    void n() {
        Coordinate c = origin.N(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    void s() {
        Coordinate c = origin.S(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    void SO() {
        Coordinate c = origin.SO(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

    @Test
    void SE() {
        Coordinate c = origin.SE(Mode.FLAT);
        assertNotNull(c);
        assertNotEquals(origin, c);
    }

}