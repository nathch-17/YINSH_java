package sae;

import iut.sae.CoordinateDoubled;

import org.junit.Test;

import static org.junit.Assert.*;


public class CoordinateDoubledTest {
    @Test
    public void testConstructeur(){
        CoordinateDoubled c = new CoordinateDoubled(4,2);
        assertNotNull(c);

    }


}