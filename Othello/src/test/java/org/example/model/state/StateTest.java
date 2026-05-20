package org.example.model.state;

import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import iut.sae.CoordinateDoubled;
import org.example.model.Team;
import org.example.model.factory.FactoryCube;
import org.example.model.tokens.Pawn;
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
    void isInFiled() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c1 = new CoordinateCube(0, 0, 0);
        Coordinate c2 = new CoordinateCube(1, -1, 0);
        board.put(c1, new Ring(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);


        assertTrue(state.isInFiled(c1));

        assertFalse(state.isInFiled(c2));

    }
    @Test
    void isInFiledNull() {
        State state = new State(new HashMap<>(), Team.WHITE, new ArrayList<>(), Mode.FLAT);
        assertFalse(state.isInFiled(null));
    }

//Pas encore de gagnant
    @Test
    void winnerNoRingRemoved() {
        Map<Coordinate, Token> board = new HashMap<>();
        for (int i = 0; i < 5; i++) {
            board.put(new CoordinateCube(i, -i, 0), new Ring(Team.WHITE));
            board.put(new CoordinateCube(i, 0, -i), new Ring(Team.BLACK));
        }
        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
        assertNull(state.winner());
    }


    @Test
    void winnerWhiteWins() {
        Map<Coordinate, Token> board = new HashMap<>();
        board.put(new CoordinateCube(0, 0, 0), new Ring(Team.WHITE));
        board.put(new CoordinateCube(1, -1, 0), new Ring(Team.WHITE));
        for (int i = 0; i < 5; i++) {
            board.put(new CoordinateCube(i, 0, -i), new Ring(Team.BLACK));
        }
        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
        assertEquals(Team.WHITE, state.winner());
    }

    @Test
    void winnerBlackWins() {
        Map<Coordinate, Token> board = new HashMap<>();
        for (int i = 0; i < 5; i++) {
            board.put(new CoordinateCube(i, -i, 0), new Ring(Team.WHITE));
        }
        board.put(new CoordinateCube(0, 0, 0), new Ring(Team.BLACK));
        board.put(new CoordinateCube(1, 0, -1), new Ring(Team.BLACK));
        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
        assertEquals(Team.BLACK, state.winner());
    }
    @Test
    void winnerNotYetOneRingRemoved() {
        Map<Coordinate, Token> board = new HashMap<>();
        for (int i = 0; i < 4; i++) {
            board.put(new CoordinateCube(i, -i, 0), new Ring(Team.WHITE));
        }
        for (int i = 0; i < 5; i++) {
            board.put(new CoordinateCube(i, 0, -i), new Ring(Team.BLACK));
        }
        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
        assertNull(state.winner());
    }

    @Test
    void removeTokenExistingRing() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c = new CoordinateCube(0, 0, 0);
        board.put(c, new Ring(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        IState newState = state.removeToken(c);
        assertNull(newState.board().get(c));
    }

    @Test
    void removeTokenExistingPawn() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c = new CoordinateCube(1, -1, 0);
        board.put(c, new Pawn(Team.BLACK));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        IState newState = state.removeToken(c);
        assertNull(newState.board().get(c));
    }

    @Test
    void removeTokenEmptyCell() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c = new CoordinateCube(0, 0, 0);

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        IState newState = state.removeToken(c);
        assertNull(newState.board().get(c));
    }




    @Test
    void toggleTokenPlacesRingOnEmptyCell() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c = new CoordinateCube(0, 0, 0);

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        IState newState = state.toggleToken(c, Team.WHITE, Ring.class);
        assertNotNull(newState.board().get(c));
        assertInstanceOf(Ring.class, newState.board().get(c));
        assertEquals(Team.WHITE, newState.board().get(c).getTeam());
    }

    @Test
    void toggleTokenRemovesSameTokenSameTeam() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c = new CoordinateCube(0, 0, 0);
        board.put(c, new Ring(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        IState newState = state.toggleToken(c, Team.WHITE, Ring.class);
        assertNull(newState.board().get(c));
    }

    @Test
    void toggleTokenReplacesDifferentTeam() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c = new CoordinateCube(0, 0, 0);
        board.put(c, new Ring(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        IState newState = state.toggleToken(c, Team.BLACK, Ring.class);
        assertNotNull(newState.board().get(c));
        assertEquals(Team.BLACK, newState.board().get(c).getTeam());
    }

    @Test
    void toggleTokenReplacesDifferentTokenType() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c = new CoordinateCube(0, 0, 0);
        board.put(c, new Ring(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        IState newState = state.toggleToken(c, Team.WHITE, Pawn.class);
        assertNotNull(newState.board().get(c));
        assertInstanceOf(Pawn.class, newState.board().get(c));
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