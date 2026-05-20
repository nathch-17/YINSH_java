package org.example.model.state;

import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import org.example.model.Team;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Token;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class IStateTest {

    @Test
    void getPawnsLines() {
        Map<Coordinate, Token> board = new HashMap<>();

        board.put(new CoordinateCube(0, 0, 0), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -1, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -2, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -3, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -4, 4), new Pawn(Team.BLACK));

        List<Set<Coordinate>> result = IState.getPawnsLines(board);
        assertEquals(1, result.size());
    }
}