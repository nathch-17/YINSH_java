package org.example.model.state;

import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import iut.sae.CoordinateDoubled;
import org.example.model.Team;
import org.example.model.factory.FactoryCube;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;
import org.junit.jupiter.api.Test;

import javax.sound.sampled.Line;
import java.util.*;

import static org.example.model.Team.WHITE;
import static org.junit.jupiter.api.Assertions.*;

class StateTest {
    IState state = new FactoryCube().emptyState();




    @Test
    void testConstructeur() {
        // Arrange : on prépare les données
        Map<Coordinate, Token> board = new HashMap<>();
        board.put(new CoordinateCube(0, 0, 0), new Ring(Team.WHITE));

        List<Set<Coordinate>> lines = new ArrayList<>(); // ou le type que tu utilises

        // Act : on crée le State
        State state = new State(board, Team.WHITE, lines, Mode.FLAT);

        // Assert : on vérifie que tout est bien stocké
        assertEquals(board, state.board());
        assertEquals(Team.WHITE, state.turn());
        assertEquals(lines, state.lines());
        assertEquals(Mode.FLAT, state.getMode());
    }

    @Test
    void testConstructeurAvecCoordinateCube() {
        Map<Coordinate, Token> board = new HashMap<>();
        board.put(new CoordinateCube(1, -1, 0), new Ring(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        assertEquals(Team.WHITE, state.turn());
        assertEquals(Mode.FLAT, state.getMode());
        assertTrue(state.board().containsKey(new CoordinateCube(1, -1, 0)));
    }

    @Test
    void testConstructeurAvecCoordinateDoubled() {
        Map<Coordinate, Token> board = new HashMap<>();
        board.put(new CoordinateDoubled(2, 0), new Ring(Team.BLACK));

        State state = new State(board, Team.BLACK, new ArrayList<>(), Mode.POINTY);

        assertEquals(Team.BLACK, state.turn());
        assertEquals(Mode.POINTY, state.getMode());
        assertTrue(state.board().containsKey(new CoordinateDoubled(2, 0)));
    }


    @Test
    void testInvalideConstructeur(){

    }

    @Test
    void isInFiled() {
    }



    @Test
    void winner() {
    }

    @Test
    void removeToken() {
    }

    @Test
    void toggleToken() {
    }

    @Test
    void testEquals() {
    }

    @Test
    void testHashCode() {
    }

    @Test
    void move() {
    }

    @Test
    void availableMoves() {
    }

    @Test
    void board() {
    }

    @Test
    void rings() {
    }

    @Test
    void lines() {
    }

    @Test
    void turn() {
    }

    @Test
    void pawns() {
    }

    @Test
    void removeLine() {
    }
}