package org.example.model.factory;

import org.example.model.Team;
import org.example.model.state.IState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactoryDoubledTest {

    @Test
    void emptyState() {
        FactoryDoubled factory = new FactoryDoubled();
        IState state = factory.emptyState();

        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertNotNull(state.turn());
    }

    @Test
    void testState() {
        IState state = new FactoryDoubled().testState();
        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertEquals(Team.WHITE, state.turn());
        assertEquals(5, state.rings().get(Team.WHITE).size());
        assertEquals(5, state.rings().get(Team.BLACK).size());
        assertTrue(state.lines().isEmpty());
    }

    @Test
    void stateForBlackLineTest() {
        IState state = new FactoryDoubled().stateForBlackLineTest();
        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertEquals(Team.WHITE, state.turn());
        assertFalse(state.lines().isEmpty());
    }

    @Test
    void stateForWhiteLineTest() {
        IState state = new FactoryDoubled().stateForWhiteLineTest();
        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertEquals(Team.WHITE, state.turn());
        assertFalse(state.lines().isEmpty());
    }

    @Test
    void doubleLineStateTest() {
        IState state = new FactoryDoubled().doubleLineStateTest();
        assertNotNull(state);
        assertEquals(91, state.board().size());
        assertEquals(Team.WHITE, state.turn());
        assertEquals(2, state.lines().size());
    }

}