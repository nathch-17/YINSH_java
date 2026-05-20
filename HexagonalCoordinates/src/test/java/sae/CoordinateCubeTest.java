package sae;

import enumeration.Mode;
import exception.InvalideParameterException;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import iut.sae.Point;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;



public class CoordinateCubeTest {

    @Test
    public void testConstructeur(){
        CoordinateCube consCube = new CoordinateCube(1, 2, -3);
        assertEquals(1, consCube.getQ());
        assertEquals(2, consCube.getR());
        assertEquals(-3, consCube.getS());
    }

    @Test
    public void testConstructeurInvalide(){
        assertThrows(IllegalArgumentException.class, () -> {
            new CoordinateCube(1, 1, 1);
        });
    }

    @Test
    public void testTo2DCoordinate(){
        Coordinate co = new CoordinateCube(4,-5,1);
        Point po = co.to2DCoordinate();
        assertEquals(po.x(),0);
        assertEquals(po.y(),12);
    }

    @Test
    public void testTo2DCoordinateOrigine(){
        Coordinate co = new CoordinateCube(0,0,0);
        Point po = co.to2DCoordinate();
        assertEquals(po.x(),5);
        assertEquals(po.y(),9);
    }

    @Test
    public void testTo2DCoordinateCoNegative(){
        Coordinate co = new CoordinateCube(-1,5,-4);
        Point po = co.to2DCoordinate();
        assertEquals(po.x(),10);
        assertEquals(po.y(),12);
    }

    /*NO*/
    @Test
    public void testNOModeFlat(){
        Coordinate co = new CoordinateCube(-1,5,-4);
        CoordinateCube newCo = (CoordinateCube) co.NO(Mode.FLAT);
        assertEquals(newCo.getQ(),-2);
        assertEquals(newCo.getR(),5);
        assertEquals(newCo.getS(),-3);
    }
    @Test
    public void testNOModePointy(){
        Coordinate co = new CoordinateCube(-1,5,-4);
        CoordinateCube newCo = (CoordinateCube) co.NO(Mode.POINTY);
        assertEquals(newCo.getQ(),-1);
        assertEquals(newCo.getR(),4);
        assertEquals(newCo.getS(),-3);
    }

    /*NE*/
    @Test
    public void testNEModeFlat(){
        Coordinate co = new CoordinateCube(-1,5,-4);
        CoordinateCube newCo = (CoordinateCube) co.NE(Mode.FLAT);
        assertEquals(newCo.getQ(),0);
        assertEquals(newCo.getR(),4);
        assertEquals(newCo.getS(),-4);
    }
    @Test
    public void testNEModePointy(){
        Coordinate co = new CoordinateCube(-1,5,-4);
        CoordinateCube newCo = (CoordinateCube) co.NE(Mode.POINTY);
        assertEquals(newCo.getQ(),0);
        assertEquals(newCo.getR(),4);
        assertEquals(newCo.getS(),-4);
    }

    /*E*/
    @Test
    public void testEModeFlat(){
        Coordinate co = new CoordinateCube(-1,5,-4);
        assertThrows(InvalideParameterException.class, () -> {
            CoordinateCube newCo = (CoordinateCube) co.E(Mode.FLAT);
        });
    }
    @Test
    public void testEModePointy(){
        Coordinate co = new CoordinateCube(1,0,-1);
        CoordinateCube newCo = (CoordinateCube) co.E(Mode.POINTY);
        assertEquals(newCo.getQ(),2);
        assertEquals(newCo.getR(),0);
        assertEquals(newCo.getS(),-2);
    }

    /*O*/
    @Test
    public void testOModeFlat(){
        Coordinate co = new CoordinateCube(1,0,-1);
        assertThrows(InvalideParameterException.class, () -> {
            CoordinateCube newCo = (CoordinateCube) co.O(Mode.FLAT);
        });
    }
    @Test
    public void testOModePointy(){
        Coordinate co = new CoordinateCube(1,0,-1);
        CoordinateCube newCo = (CoordinateCube) co.O(Mode.POINTY);
        assertEquals(newCo.getQ(),0);
        assertEquals(newCo.getR(),0);
        assertEquals(newCo.getS(),0);
    }

    /*N*/
    @Test
    public void testNModeFlat(){
        Coordinate co = new CoordinateCube(1,0,-1);
        CoordinateCube newCo = (CoordinateCube) co.N(Mode.FLAT);
        assertEquals(newCo.getQ(),1);
        assertEquals(newCo.getR(),-1);
        assertEquals(newCo.getS(),0);
    }
    @Test
    public void testNModePointy(){
        Coordinate co = new CoordinateCube(1,0,-1);
        assertThrows(InvalideParameterException.class, () -> {
            CoordinateCube newCo = (CoordinateCube) co.N(Mode.POINTY);
        });
    }

    /*S*/
    @Test
    public void testSModeFlat(){
        Coordinate co = new CoordinateCube(1,0,-1);
        CoordinateCube newCo = (CoordinateCube) co.S(Mode.FLAT);
        assertEquals(newCo.getQ(),1);
        assertEquals(newCo.getR(),1);
        assertEquals(newCo.getS(),-2);
    }
    @Test
    public void testSModePointy(){
        Coordinate co = new CoordinateCube(1,0,-1);
        assertThrows(InvalideParameterException.class, () -> {
            CoordinateCube newCo = (CoordinateCube) co.S(Mode.POINTY);
        });
    }

    /*SO*/
    @Test
    public void testSOModeFlat(){
        Coordinate co = new CoordinateCube(1,0,-1);
        CoordinateCube newCo = (CoordinateCube) co.SO(Mode.FLAT);
        assertEquals(newCo.getQ(),0);
        assertEquals(newCo.getR(),1);
        assertEquals(newCo.getS(),-1);
    }
    @Test
    public void testSOModePointy(){
        Coordinate co = new CoordinateCube(1,0,-1);
        CoordinateCube newCo = (CoordinateCube) co.SO(Mode.POINTY);
        assertEquals(newCo.getQ(),0);
        assertEquals(newCo.getR(),1);
        assertEquals(newCo.getS(),-1);
    }

    /*SE*/
    @Test
    public void testSEModeFlat(){
        Coordinate co = new CoordinateCube(1,0,-1);
        CoordinateCube newCo = (CoordinateCube) co.SE(Mode.FLAT);
        assertEquals(newCo.getQ(),2);
        assertEquals(newCo.getR(),0);
        assertEquals(newCo.getS(),-2);
    }
    @Test
    public void testSEModePointy(){
        Coordinate co = new CoordinateCube(1,0,-1);
        CoordinateCube newCo = (CoordinateCube) co.SE(Mode.POINTY);
        assertEquals(newCo.getQ(),1);
        assertEquals(newCo.getR(),1);
        assertEquals(newCo.getS(),-2);
    }
}