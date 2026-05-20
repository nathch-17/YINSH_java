package org.example.model.factory;

import org.example.model.Team;
import org.example.model.state.IState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactoryCubeTest {

    @Test
    void emptyState() {
        FactoryCube factory = new FactoryCube();
        IState state = factory.emptyState();

        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertNotNull(state.turn());
    }

    @Test
    void testState() {
        IState state = new FactoryCube().testState();
        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertEquals(Team.WHITE, state.turn());
        assertEquals(5, state.rings().get(Team.WHITE).size());
        assertEquals(5, state.rings().get(Team.BLACK).size());
        assertTrue(state.lines().isEmpty());
    }

    @Test
    void stateForBlackLineTest() {
        IState state = new FactoryCube().stateForBlackLineTest();
        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertEquals(Team.WHITE, state.turn());
        assertFalse(state.lines().isEmpty());
    }

    @Test
    void stateForWhiteLineTest() {
        IState state = new FactoryCube().stateForWhiteLineTest();
        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertEquals(Team.WHITE, state.turn());
        assertFalse(state.lines().isEmpty());
    }

    @Test
    void doubleLineStateTest() {
        IState state = new FactoryCube().doubleLineStateTest();
        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertEquals(Team.WHITE, state.turn());
    }
}