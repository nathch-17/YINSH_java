import enumeration.Mode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.security.InvalidParameterException;

import static org.junit.jupiter.api.Assertions.*;

class CoordinateTest {
    CoordinateCube origin = new CoordinateCube(0,0,0);

    @org.junit.jupiter.api.Test
    void to2DCoordinate() {

    }

    @org.junit.jupiter.api.Test
    void toDir() {
    }

    @org.junit.jupiter.api.Test
    void getNeighbors() {
    }
    //-------TEST BETWEEN------------

    @Test
    void valideBetween(){
        CoordinateCube a = new CoordinateCube(0,0,0);
        CoordinateCube b = new CoordinateCube(2,-2,0);
        assertDoesNotThrow(()-> a.between(b);

    }


    //-------------Test des directions----------------------

    //FLAT seulement : N, S

    @Test
    void nRefusePointy(){
        assertThrows(InvalidParameterException.class,()->origin.N(Mode.POINTY));

    }
    @Test
    void sRefusePointy(){
        assertThrows(InvalidParameterException.class,()->origin.S(Mode.POINTY));

    }
    //POINTY seulement : E, O

    @Test
    void eRefuseFlat(){
        assertThrows(InvalidParameterException.class,()->origin.E(Mode.FLAT));

    }

    @Test
    void oRefusePointy(){
        assertThrows(InvalidParameterException.class,()->origin.O(Mode.FLAT));


    }

    //NE,NO,SO,SE accpetent les deux modes

    @Test
    void nAccepteFlatEtPointy(){
        assertDoesNotThrow(()-> origin.NE(Mode.FLAT));
        assertDoesNotThrow(()-> origin.NE(Mode.POINTY));
        assertDoesNotThrow(()-> origin.SE(Mode.FLAT));
        assertDoesNotThrow(()-> origin.SO(Mode.POINTY));
    }




}