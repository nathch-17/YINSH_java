package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TeamTest {

    @Test
    void other() {
        assertEquals(Team.WHITE, Team.BLACK.other());
        assertEquals(Team.BLACK, Team.WHITE.other());
    }
}