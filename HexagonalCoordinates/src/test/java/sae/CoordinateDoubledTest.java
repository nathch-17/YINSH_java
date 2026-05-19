package sae;

import iut.sae.CoordinateDoubled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordinateDoubledTest {
    @Test
    void testConstructeur(){
        CoordinateDoubled c = new CoordinateDoubled(4,2);
        assertNotNull(c);

    }


}