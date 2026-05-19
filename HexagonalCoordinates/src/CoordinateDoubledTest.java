import enumeration.Direction;
import enumeration.Mode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CoordinateDoubledTest {

    @Test
    void testConstructeur(){
        CoordinateDoubled c = new CoordinateDoubled(4, 2);
        assertNotNull(c);
    }

    @Test
    void testToDir(){
        CoordinateDoubled c = new CoordinateDoubled(4, 2);
        Coordinate voisin = c.toDir(Mode.POINTY, Direction.E);
        assertNotNull(voisin);
    }

    @Test
    void testGetNeighbors(){
        CoordinateDoubled c = new CoordinateDoubled(4, 2);
        List<Coordinate> voisins = c.getNeighbors(Mode.POINTY);
        assertNotNull(voisins);
        assertFalse(voisins.isEmpty());
    }

    @Test
    void testBetween(){
        CoordinateDoubled a = new CoordinateDoubled(0, 0);
        CoordinateDoubled b = new CoordinateDoubled(4, 0);
        List<Coordinate> entre = a.between(Mode.POINTY, b);
        assertNotNull(entre);
    }

    @Test
    void testTo2DCoordinate(){
        CoordinateDoubled c = new CoordinateDoubled(2, 4);
        Point p = c.to2DCoordinate();
        assertNotNull(p);
    }



}