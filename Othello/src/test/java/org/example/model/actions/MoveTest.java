package org.example.model.actions;

import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import iut.sae.CoordinateDoubled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class MoveTest {

    @Test
    void constructorShouldInitializeFromAndTo() {
        Coordinate from = new CoordinateDoubled(1, 2);
        Coordinate to = new CoordinateDoubled(3, 4);

        Move move = new Move(from, to);

        assertSame(from, move.getFrom());
        assertSame(to, move.getTo());
    }

    @Test
    void setFromShouldUpdateFromCoordinate() {
        Coordinate from = new CoordinateDoubled(1, 2);
        Coordinate to = new CoordinateDoubled(3, 4);
        Move move = new Move(from, to);

        Coordinate newFrom = new CoordinateDoubled(5, 6);
        move.setFrom(newFrom);

        assertSame(newFrom, move.getFrom());
    }

    @Test
    void setToShouldUpdateToCoordinate() {
        Coordinate from = new CoordinateDoubled(1, 2);
        Coordinate to = new CoordinateDoubled(3, 4);
        Move move = new Move(from, to);

        Coordinate newTo = new CoordinateDoubled(7, 8);
        move.setTo(newTo);

        assertSame(newTo, move.getTo());
    }

    @Test
    void gettersShouldReturnExactReferencesGivenInConstructor() {
        Coordinate from = new CoordinateDoubled(10, 20);
        Coordinate to = new CoordinateDoubled(30, 40);

        Move move = new Move(from, to);

        assertSame(from, move.getFrom());
        assertSame(to, move.getTo());
    }
}