import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordinateCubeTest {


    @Test
    void testConstructeur() {
        CoordinateCube consCube = new CoordinateCube(1, 2, -3);
        assertEquals(1, consCube.getQ());
        assertEquals(2, consCube.getR());
        assertEquals(-3, consCube.getS());


    }

    @Test
    void testConstructeurInvalide() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CoordinateCube(1, 1, 1);
        });

    }

    @Test
    void testValideGetter() {
        CoordinateCube consCube = new CoordinateCube(1, 2, -3);
        assertEquals(1, consCube.getQ());
        assertEquals(2, consCube.getR());
        assertEquals(-3, consCube.getS());


    }

    @Test
    void testInvalideGetter(){
        CoordinateCube consCube = new CoordinateCube(1, 2, -3);
        assertNotEquals(2, consCube.getQ());
        assertNotEquals(3, consCube.getR());
        assertNotEquals(3, consCube.getS());

    }
}