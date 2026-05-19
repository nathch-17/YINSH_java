package org.example.model.factory;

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
}