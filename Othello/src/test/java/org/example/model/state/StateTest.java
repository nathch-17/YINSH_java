package org.example.model.state;

import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import iut.sae.CoordinateDoubled;
import org.example.model.Team;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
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

        Map<Coordinate, Token> board = new HashMap<>();
        board.put(new CoordinateCube(0, 0, 0), new Ring(Team.WHITE));

        List<Set<Coordinate>> lines = new ArrayList<>();

        State state = new State(board, Team.WHITE, lines, Mode.FLAT);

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
        Map<Coordinate, Token> board = new HashMap<>();
        board.put(new CoordinateCube(0, 0, 0), new Ring(Team.WHITE));
        List<Set<Coordinate>> lines = new ArrayList<>();

        State s1 = new State(new HashMap<>(board), Team.WHITE, lines, Mode.FLAT);
        State s2 = new State(new HashMap<>(board), Team.WHITE, lines, Mode.FLAT);
        State s3 = new State(new HashMap<>(board), Team.BLACK, lines, Mode.FLAT);

        assertEquals(s1, s2);
        assertNotEquals(s1, s3);
    }

    @Test
    void testHashCode() {
        Map<Coordinate, Token> board = new HashMap<>();
        board.put(new CoordinateCube(0, 0, 0), new Ring(Team.WHITE));
        List<Set<Coordinate>> lines = new ArrayList<>();

        State s1 = new State(new HashMap<>(board), Team.WHITE, lines, Mode.FLAT);
        State s2 = new State(new HashMap<>(board), Team.WHITE, lines, Mode.FLAT);

        assertEquals(s1.hashCode(), s2.hashCode());
    }

    @Test
    void move() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate from = new CoordinateCube(0, 0, 0);
        Coordinate to = new CoordinateCube(0, -1, 1);
        board.put(from, new Ring(Team.WHITE));
        board.put(to, null);

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
        IState newState = state.move(new Move(from, to));

        assertInstanceOf(Pawn.class, newState.board().get(from));
        assertEquals(Team.WHITE, newState.board().get(from).getTeam());
        assertInstanceOf(Ring.class, newState.board().get(to));
        assertEquals(Team.WHITE, newState.board().get(to).getTeam());
        assertEquals(Team.BLACK, newState.turn());
    }

    @Test
    void availableMoves() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate ringPos = new CoordinateCube(0, 0, 0);
        Coordinate n1 = new CoordinateCube(0, -1, 1);
        Coordinate n2 = new CoordinateCube(0, -2, 2);
        Coordinate pawnPos = new CoordinateCube(1, -1, 0);
        Coordinate afterPawn = new CoordinateCube(2, -2, 0);
        Coordinate afterPawn2 = new CoordinateCube(3, -3, 0);

        board.put(ringPos, new Ring(Team.WHITE));
        board.put(n1, null);
        board.put(n2, null);
        board.put(pawnPos, new Pawn(Team.BLACK));
        board.put(afterPawn, null);
        board.put(afterPawn2, null);

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
        Set<Coordinate> moves = state.availableMoves(ringPos);

        assertTrue(moves.contains(n1));
        assertTrue(moves.contains(n2));
        assertFalse(moves.contains(pawnPos));
        assertTrue(moves.contains(afterPawn));
        assertFalse(moves.contains(afterPawn2));
    }

    @Test
    void board() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate c = new CoordinateCube(0, 0, 0);
        board.put(c, new Ring(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        assertEquals(board, state.board());
        assertTrue(state.board().containsKey(c));
        assertInstanceOf(Ring.class, state.board().get(c));
    }

    @Test
    void rings() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate whiteRingPos = new CoordinateCube(0, 0, 0);
        Coordinate blackRingPos = new CoordinateCube(1, -1, 0);
        Coordinate whitePawnPos = new CoordinateCube(2, -2, 0);
        board.put(whiteRingPos, new Ring(Team.WHITE));
        board.put(blackRingPos, new Ring(Team.BLACK));
        board.put(whitePawnPos, new Pawn(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
        Map<Team, List<Coordinate>> rings = state.rings();

        assertEquals(1, rings.get(Team.WHITE).size());
        assertTrue(rings.get(Team.WHITE).contains(whiteRingPos));
        assertEquals(1, rings.get(Team.BLACK).size());
        assertFalse(rings.get(Team.WHITE).contains(whitePawnPos));
        assertTrue(rings.get(Team.BLACK).contains(blackRingPos));
    }

    @Test
    void lines() {
        Set<Coordinate> line = new HashSet<>();
        line.add(new CoordinateCube(0, 0, 0));
        List<Set<Coordinate>> expected = new ArrayList<>();
        expected.add(line);

        State state = new State(new HashMap<>(), Team.WHITE, expected, Mode.FLAT);

        assertEquals(expected, state.lines());
    }

    @Test
    void turn() {
        State white = new State(new HashMap<>(), Team.WHITE, new ArrayList<>(), Mode.FLAT);
        State black = new State(new HashMap<>(), Team.BLACK, new ArrayList<>(), Mode.FLAT);

        assertEquals(Team.WHITE, white.turn());
        assertEquals(Team.BLACK, black.turn());
    }

    @Test
    void pawns() {
        Map<Coordinate, Token> board = new HashMap<>();
        Coordinate wp = new CoordinateCube(0, 0, 0);
        Coordinate bp = new CoordinateCube(1, -1, 0);
        Coordinate wr = new CoordinateCube(2, -2, 0);
        board.put(wp, new Pawn(Team.WHITE));
        board.put(bp, new Pawn(Team.BLACK));
        board.put(wr, new Ring(Team.WHITE));

        State state = new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);

        List<Coordinate> whitePawns = state.pawns(Team.WHITE);
        assertEquals(1, whitePawns.size());
        assertTrue(whitePawns.contains(wp));
        assertFalse(whitePawns.contains(wr));

        List<Coordinate> blackPawns = state.pawns(Team.BLACK);
        assertEquals(1, blackPawns.size());
        assertTrue(blackPawns.contains(bp));
    }

    @Test
    void removeLine() {
        Map<Coordinate, Token> board = new HashMap<>();

        Coordinate p1 = new CoordinateCube(0, 0, 0);
        Coordinate p2 = new CoordinateCube(0, -1, 1);
        Coordinate p3 = new CoordinateCube(0, -2, 2);
        Coordinate p4 = new CoordinateCube(0, -3, 3);
        Coordinate p5 = new CoordinateCube(0, -4, 4);
        board.put(p1, new Pawn(Team.BLACK));
        board.put(p2, new Pawn(Team.BLACK));
        board.put(p3, new Pawn(Team.BLACK));
        board.put(p4, new Pawn(Team.BLACK));
        board.put(p5, new Pawn(Team.BLACK));

        Coordinate ringPos = new CoordinateCube(1, 0, -1);
        board.put(ringPos, new Ring(Team.BLACK));

        Set<Coordinate> line = new HashSet<>(Arrays.asList(p1, p2, p3, p4, p5));
        List<Set<Coordinate>> lines = new ArrayList<>();
        lines.add(line);

        State state = new State(board, Team.BLACK, lines, Mode.FLAT);
        IState newState = state.removeLine(new RemoveLine(line, ringPos));

        assertNull(newState.board().get(p1));
        assertNull(newState.board().get(p2));
        assertNull(newState.board().get(p3));
        assertNull(newState.board().get(p4));
        assertNull(newState.board().get(p5));
        assertNull(newState.board().get(ringPos));
        assertTrue(newState.lines().isEmpty());
    }
}