package sae;

import iut.sae.CoordinateCube;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CoordinateCubeTest {

    @Test
    void testConstructeur(){
        CoordinateCube consCube = new CoordinateCube(1, 2, -3);
        assertEquals(1, consCube.getQ());
        assertEquals(2, consCube.getR());
        assertEquals(-3, consCube.getS());
    }

    @Test
    void testConstructeurInvalide(){
        assertThrows(IllegalArgumentException.class, () -> {
            new CoordinateCube(1, 1, 1);
        });
    }
}