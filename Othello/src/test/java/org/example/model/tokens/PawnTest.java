package org.example.model.tokens;

import org.example.model.Team;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PawnTest {

    @Test
    void changeTeam() {
        Pawn pawn = new Pawn(Team.BLACK);
        pawn.changeTeam();
        assertEquals(Team.WHITE, pawn.getTeam());
    }

    @Test
    void testClone() {
        Pawn pawn = new Pawn(Team.BLACK);
        Token clone = pawn.clone();
        assertEquals(pawn.getTeam(), clone.getTeam());
        assertNotSame(pawn, clone);
    }
}