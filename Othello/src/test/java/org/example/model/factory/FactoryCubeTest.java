package org.example.model.factory;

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
}