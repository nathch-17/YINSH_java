package sae;

import enumeration.Mode;
import exception.InvalideParameterException;
import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
<<<<<<< HEAD
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.assertNotNull;
=======
>>>>>>> cd79cbfe5c70541136512f623361d9291d5c1a6f


public class CoordinateDoubledTest {

    CoordinateDoubled origin = new CoordinateDoubled(5, 9);

    @Test
    public void testConstructeur(){
        CoordinateDoubled c = new CoordinateDoubled(4,2);
        assertNotNull(c);
    }

    @Test
    public void to2DCoordinateRetourneLesBonnesValeurs() {
        assertEquals(5, origin.to2DCoordinate().x());
        assertEquals(9, origin.to2DCoordinate().y());
    }

    @Test
    public void noModeFlat() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.NO(Mode.FLAT);
        assertEquals(5, newCo.getX());
        assertEquals(7, newCo.getY());
    }

    @Test
    public void noModePointy() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.NO(Mode.POINTY);
        assertEquals(4, newCo.getX());
        assertEquals(8, newCo.getY());
    }

    @Test
    public void neModeFlat() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.NE(Mode.FLAT);
        assertEquals(4, newCo.getX());
        assertEquals(10, newCo.getY());
    }

    @Test
    public void neModePointy() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.NE(Mode.POINTY);
        assertEquals(4, newCo.getX());
        assertEquals(10, newCo.getY());
    }

    @Test
    public void eModeFlatThrows() {
        assertThrows(InvalideParameterException.class, () -> origin.E(Mode.FLAT));
    }

    @Test
    public void eModePointy() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.E(Mode.POINTY);
        assertEquals(5, newCo.getX());
        assertEquals(11, newCo.getY());
    }


    @Test
    public void oModeFlatThrows() {
        assertThrows(InvalideParameterException.class, () -> origin.O(Mode.FLAT));
    }

    @Test
    public void oModePointy() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.O(Mode.POINTY);
        assertEquals(5, newCo.getX());
        assertEquals(7, newCo.getY());
    }


    @Test
    public void nModeFlatThrows() {
        assertThrows(InvalideParameterException.class, () -> origin.N(Mode.POINTY));
    }

    @Test
    public void nModeFlat() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.N(Mode.FLAT);
        assertEquals(4, newCo.getX());
        assertEquals(8, newCo.getY());
    }

    @Test
    public void sModePointyThrows() {
        assertThrows(InvalideParameterException.class, () -> origin.S(Mode.POINTY));
    }

    @Test
    public void sModeFlat() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.S(Mode.FLAT);
        assertEquals(6, newCo.getX());
        assertEquals(10, newCo.getY());
    }


    @Test
    public void soModeFlat() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.SO(Mode.FLAT);
        assertEquals(6, newCo.getX());
        assertEquals(8, newCo.getY());
    }

    @Test
    public void soModePointy() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.SO(Mode.POINTY);
        assertEquals(6, newCo.getX());
        assertEquals(8, newCo.getY());
    }


    @Test
    public void seModeFlat() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.SE(Mode.FLAT);
        assertEquals(5, newCo.getX());
        assertEquals(11, newCo.getY());
    }

    @Test
    public void seModePointy() {
        CoordinateDoubled newCo = (CoordinateDoubled) origin.SE(Mode.POINTY);
        assertEquals(6, newCo.getX());
        assertEquals(10, newCo.getY());
    }


    @Test
    public void getNeighborsSizeModeFlat() {
        assertEquals(6, origin.getNeighbors(Mode.FLAT).size());
    }

    @Test
    public void getNeighborsSizeModePointy() {
        assertEquals(6, origin.getNeighbors(Mode.POINTY).size());
    }


}