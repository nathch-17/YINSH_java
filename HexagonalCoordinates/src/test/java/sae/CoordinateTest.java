package sae;

import enumeration.Direction;
import enumeration.Mode;
import exception.DifferentAxisException;
import exception.InvalideParameterException;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;


import java.util.List;

import static enumeration.Direction.NO;
<<<<<<< HEAD
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
=======
import static org.junit.jupiter.api.Assertions.*;
>>>>>>> cd79cbfe5c70541136512f623361d9291d5c1a6f

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;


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

    @Test
    public void toDirNOModeFlat() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.FLAT, Direction.NO);
        assertEquals(-1, newCo.getQ());
        assertEquals(0,  newCo.getR());
        assertEquals(1,  newCo.getS());
    }

    @Test
    public void toDirNModeFlat() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.FLAT, Direction.N);
        assertEquals(0,  newCo.getQ());
        assertEquals(-1, newCo.getR());
        assertEquals(1,  newCo.getS());
    }

    @Test
    public void toDirNEModeFlat() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.FLAT, Direction.NE);
        assertEquals(1,  newCo.getQ());
        assertEquals(-1, newCo.getR());
        assertEquals(0,  newCo.getS());
    }

    @Test
    public void toDirSEModeFlat() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.FLAT, Direction.SE);
        assertEquals(1,  newCo.getQ());
        assertEquals(0,  newCo.getR());
        assertEquals(-1, newCo.getS());
    }

    @Test
    public void toDirSModeFlat() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.FLAT, Direction.S);
        assertEquals(0,  newCo.getQ());
        assertEquals(1,  newCo.getR());
        assertEquals(-1, newCo.getS());
    }

    @Test
    public void toDirSOModeFlat() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.FLAT, Direction.SO);
        assertEquals(-1, newCo.getQ());
        assertEquals(1,  newCo.getR());
        assertEquals(0,  newCo.getS());
    }

    @Test
    public void toDirEModeFlatThrows() {
        assertThrows(InvalideParameterException.class,
                () -> origin.toDir(Mode.FLAT, Direction.E));
    }

    @Test
    public void toDirOModeFlatThrows() {
        assertThrows(InvalideParameterException.class,
                () -> origin.toDir(Mode.FLAT, Direction.O));
    }

    @Test
    public void toDirNOModePointy() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.POINTY, Direction.NO);
        assertEquals(0,  newCo.getQ());
        assertEquals(-1, newCo.getR());
        assertEquals(1,  newCo.getS());
    }

    @Test
    public void toDirNEModePointy() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.POINTY, Direction.NE);
        assertEquals(1,  newCo.getQ());
        assertEquals(-1, newCo.getR());
        assertEquals(0,  newCo.getS());
    }

    @Test
    public void toDirEModePointy() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.POINTY, Direction.E);
        assertEquals(1,  newCo.getQ());
        assertEquals(0,  newCo.getR());
        assertEquals(-1, newCo.getS());
    }

    @Test
    public void toDirSEModePointy() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.POINTY, Direction.SE);
        assertEquals(0,  newCo.getQ());
        assertEquals(1,  newCo.getR());
        assertEquals(-1, newCo.getS());
    }

    @Test
    public void toDirSOModePointy() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.POINTY, Direction.SO);
        assertEquals(-1, newCo.getQ());
        assertEquals(1,  newCo.getR());
        assertEquals(0,  newCo.getS());
    }

    @Test
    public void toDirOModePointy() {
        CoordinateCube newCo = (CoordinateCube) origin.toDir(Mode.POINTY, Direction.O);
        assertEquals(-1, newCo.getQ());
        assertEquals(0,  newCo.getR());
        assertEquals(1,  newCo.getS());
    }

    @Test
    public void toDirNModePointyThrows() {
        assertThrows(InvalideParameterException.class,
                () -> origin.toDir(Mode.POINTY, Direction.N));
    }

    @Test
    public void toDirSModePointyThrows() {
        assertThrows(InvalideParameterException.class,
                () -> origin.toDir(Mode.POINTY, Direction.S));
    }

    @Test
    public void getNeighborsModeFlat() {
        List<Coordinate> neighbors = origin.getNeighbors(Mode.FLAT);

        assertEquals(6, neighbors.size());

        CoordinateCube no = (CoordinateCube) neighbors.get(0);
        assertEquals(-1, no.getQ());
        assertEquals(0,  no.getR());
        assertEquals(1,  no.getS());

        CoordinateCube n = (CoordinateCube) neighbors.get(1);
        assertEquals(0,  n.getQ());
        assertEquals(-1, n.getR());
        assertEquals(1,  n.getS());

        CoordinateCube ne = (CoordinateCube) neighbors.get(2);
        assertEquals(1,  ne.getQ());
        assertEquals(-1, ne.getR());
        assertEquals(0,  ne.getS());

        CoordinateCube so = (CoordinateCube) neighbors.get(3);
        assertEquals(-1, so.getQ());
        assertEquals(1,  so.getR());
        assertEquals(0,  so.getS());

        CoordinateCube s = (CoordinateCube) neighbors.get(4);
        assertEquals(0,  s.getQ());
        assertEquals(1,  s.getR());
        assertEquals(-1, s.getS());

        CoordinateCube se = (CoordinateCube) neighbors.get(5);
        assertEquals(1,  se.getQ());
        assertEquals(0,  se.getR());
        assertEquals(-1, se.getS());
    }

    @Test
    public void getNeighborsModePointy() {
        List<Coordinate> neighbors = origin.getNeighbors(Mode.POINTY);

        assertEquals(6, neighbors.size());

        CoordinateCube o = (CoordinateCube) neighbors.get(0);
        assertEquals(-1, o.getQ());
        assertEquals(0,  o.getR());
        assertEquals(1,  o.getS());

        CoordinateCube e = (CoordinateCube) neighbors.get(1);
        assertEquals(1,  e.getQ());
        assertEquals(0,  e.getR());
        assertEquals(-1, e.getS());

        CoordinateCube ne = (CoordinateCube) neighbors.get(2);
        assertEquals(1,  ne.getQ());
        assertEquals(-1, ne.getR());
        assertEquals(0,  ne.getS());

        CoordinateCube no = (CoordinateCube) neighbors.get(3);
        assertEquals(0,  no.getQ());
        assertEquals(-1, no.getR());
        assertEquals(1,  no.getS());

        CoordinateCube so = (CoordinateCube) neighbors.get(4);
        assertEquals(-1, so.getQ());
        assertEquals(1,  so.getR());
        assertEquals(0,  so.getS());

        CoordinateCube se = (CoordinateCube) neighbors.get(5);
        assertEquals(0,  se.getQ());
        assertEquals(1,  se.getR());
        assertEquals(-1, se.getS());
    }

    @Test
    public void getNeighborsSizeFlat() {
        assertEquals(6, origin.getNeighbors(Mode.FLAT).size());
    }

    @Test
    public void getNeighborsSizePointy() {
        assertEquals(6, origin.getNeighbors(Mode.POINTY).size());
    }

    @Test
    public void betweenDirectionNModeFlat() throws DifferentAxisException {
        Coordinate to = new CoordinateCube(0, -3, 3);
        List<Coordinate> result = origin.between(Mode.FLAT, to);

        assertEquals(2, result.size());

        CoordinateCube first = (CoordinateCube) result.get(0);
        assertEquals(0,  first.getQ());
        assertEquals(-1, first.getR());
        assertEquals(1,  first.getS());

        CoordinateCube second = (CoordinateCube) result.get(1);
        assertEquals(0,  second.getQ());
        assertEquals(-2, second.getR());
        assertEquals(2,  second.getS());
    }

    @Test
    public void betweenDirectionSEModeFlat() throws DifferentAxisException {
        Coordinate to = new CoordinateCube(3, 0, -3);
        List<Coordinate> result = origin.between(Mode.FLAT, to);

        assertEquals(2, result.size());

        CoordinateCube first = (CoordinateCube) result.get(0);
        assertEquals(1,  first.getQ());
        assertEquals(0,  first.getR());
        assertEquals(-1, first.getS());

        CoordinateCube second = (CoordinateCube) result.get(1);
        assertEquals(2,  second.getQ());
        assertEquals(0,  second.getR());
        assertEquals(-2, second.getS());
    }

    @Test
    public void betweenDirectionEModePointy() throws DifferentAxisException {
        Coordinate to = new CoordinateCube(3, 0, -3);
        List<Coordinate> result = origin.between(Mode.POINTY, to);

        assertEquals(2, result.size());

        CoordinateCube first = (CoordinateCube) result.get(0);
        assertEquals(1,  first.getQ());
        assertEquals(0,  first.getR());
        assertEquals(-1, first.getS());

        CoordinateCube second = (CoordinateCube) result.get(1);
        assertEquals(2,  second.getQ());
        assertEquals(0,  second.getR());
        assertEquals(-2, second.getS());
    }


    @Test
    public void betweenVoisinDirectModeFlat() throws DifferentAxisException {
        Coordinate to = new CoordinateCube(0, -1, 1); // voisin N direct
        List<Coordinate> result = origin.between(Mode.FLAT, to);
        assertEquals(0, result.size());
    }

    @Test
    public void betweenVoisinDirectModePointy() throws DifferentAxisException {
        Coordinate to = new CoordinateCube(1, 0, -1);
        List<Coordinate> result = origin.between(Mode.POINTY, to);
        assertEquals(0, result.size());
    }

    @Test
    public void betweenDifferentAxisModeFlat() {
        Coordinate to = new CoordinateCube(1, -2, 1);
        assertThrows(DifferentAxisException.class,
                () -> origin.between(Mode.FLAT, to));
    }

    @Test
    public void betweenDifferentAxisModePointy() {
        Coordinate to = new CoordinateCube(2, -1, -1);
        assertThrows(DifferentAxisException.class,
                () -> origin.between(Mode.POINTY, to));
    }
}