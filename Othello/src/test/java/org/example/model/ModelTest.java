package org.example.model;

import iut.sae.Coordinate;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.state.IState;
import org.example.model.tokens.Token;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    private Model model;
    private FakeState fakeState;

    @BeforeEach
    void setUp() {
        fakeState = new FakeState();
        model = new Model(fakeState);
    }

    @Test
    @DisplayName("Le constructeur doit initialiser l'état courant")
    void constructorShouldSetCurrentState() {
        assertSame(fakeState, model.getCurrentState());
    }

    @Test
    @DisplayName("setCurrentState doit remplacer l'état courant")
    void setCurrentStateShouldReplaceState() {
        FakeState newState = new FakeState();

        model.setCurrentState(newState);

        assertSame(newState, model.getCurrentState());
    }

    @Test
    @DisplayName("movesFrom doit retourner les déplacements disponibles")
    void movesFromShouldReturnAvailableMoves() {
        Coordinate from = fakeState.sampleCoordinate();

        assertEquals(fakeState.availableMoves(from), model.movesFrom(from));
    }

    @Test
    @DisplayName("moveRing doit mettre à jour l'état courant")
    void moveRingShouldUpdateState() {
        Coordinate from = fakeState.sampleCoordinate();
        Coordinate to = fakeState.sampleCoordinate();

        model.moveRing(from, to);

        assertNotSame(fakeState, model.getCurrentState());
    }

    @Test
    @DisplayName("getPawnsLines doit retourner les lignes de pions")
    void getPawnsLinesShouldReturnLines() {
        assertEquals(fakeState.lines(), model.getPawnsLines());
    }

    @Test
    @DisplayName("removeLine doit mettre à jour l'état courant")
    void removeLineShouldUpdateState() {
        Set<Coordinate> line = new HashSet<>();
        line.add(fakeState.sampleCoordinate());

        model.removeLine(line, fakeState.sampleCoordinate());

        assertNotSame(fakeState, model.getCurrentState());
    }

    @Test
    @DisplayName("getBoard doit retourner le plateau")
    void getBoardShouldReturnBoard() {
        assertEquals(fakeState.board(), model.getBoard());
    }

    @Test
    @DisplayName("getTokenAt doit retourner le token à une coordonnée")
    void getTokenAtShouldReturnToken() {
        Coordinate c = fakeState.sampleCoordinate();
        assertEquals(fakeState.board().get(c), model.getTokenAt(c));
    }

    @Test
    @DisplayName("isInField doit indiquer si une coordonnée est sur le plateau")
    void isInFieldShouldCheckPresence() {
        Coordinate c = fakeState.sampleCoordinate();
        assertEquals(fakeState.board().containsKey(c), model.isInField(c));
    }

    @Test
    @DisplayName("getRings doit retourner les anneaux d'une équipe")
    void getRingsShouldReturnTeamRings() {
        Team team = Team.values()[0];
        assertEquals(fakeState.rings().get(team), model.getRings(team));
    }

    @Test
    @DisplayName("getPawn doit retourner les pions d'une équipe")
    void getPawnShouldReturnTeamPawns() {
        Team team = Team.values()[0];
        assertEquals(fakeState.pawns(team), model.getPawn(team));
    }

    @Test
    @DisplayName("getTurn doit retourner l'équipe courante")
    void getTurnShouldReturnCurrentTeam() {
        assertEquals(fakeState.turn(), model.getTurn());
    }

    @Test
    @DisplayName("clone doit créer un nouveau Model")
    void cloneShouldCreateAnotherModel() {
        Model clone = model.clone();

        assertNotSame(model, clone);
        assertSame(model.getCurrentState(), clone.getCurrentState());
    }



    private static class FakeState implements IState {

        private final Map<Coordinate, Token> board = new HashMap<>();
        private final Map<Team, List<Coordinate>> rings = new HashMap<>();
        private final List<Set<Coordinate>> lines = new ArrayList<>();
        private final Team turn = Team.values()[0];

        FakeState() {
            for (Team team : Team.values()) {
                rings.put(team, new ArrayList<>());
            }
        }

        Coordinate sampleCoordinate() {
            return null;
        }

        @Override
        public Set<Coordinate> availableMoves(Coordinate from) {
            return new HashSet<>();
        }

        @Override
        public IState move(Move move) {
            return new FakeState();
        }

        @Override
        public List<Set<Coordinate>> lines() {
            return lines;
        }

        @Override
        public IState removeLine(RemoveLine removeLine) {
            return new FakeState();
        }

        @Override
        public Map<Coordinate, Token> board() {
            return board;
        }

        @Override
        public Map<Team, List<Coordinate>> rings() {
            return rings;
        }

        @Override
        public List<Coordinate> pawns(Team team) {
            return new ArrayList<>();
        }

        @Override
        public Team turn() {
            return turn;
        }

        @Override
        public Team winner() {
            return null;
        }

        @Override
        public IState removeToken(Coordinate coordinate) {
            return new FakeState();
        }

        @Override
        public IState toggleToken(Coordinate coordinate, Team team, Class<?> tokenClass) {
            return new FakeState();
        }
    }
}