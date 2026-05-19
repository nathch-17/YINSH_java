package org.example.tokens.tokens;

import org.example.model.Team;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Ring;

import static org.junit.jupiter.api.Assertions.*;

class TokenTest {

    @org.junit.jupiter.api.Test
    void getTeam() {
        Pawn pawn = new Pawn(Team.BLACK);
        assertEquals(Team.BLACK, pawn.getTeam());
    }

    @org.junit.jupiter.api.Test
    void setTeam() {
        Pawn pawn = new Pawn(Team.BLACK);
        pawn.setTeam(Team.WHITE);
        assertEquals(Team.WHITE, pawn.getTeam());
    }

    @org.junit.jupiter.api.Test
    void charRepr() {
        Pawn pawn = new Pawn(Team.BLACK);
        assertEquals("x", pawn.charRepr());
        Ring ring = new Ring(Team.WHITE);
        assertEquals("o", ring.charRepr());
    }
}