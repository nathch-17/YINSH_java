package org.example.model.factory;

<<<<<<< HEAD
public class FactoryCube {
=======
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import iut.sae.CoordinateDoubled;
import org.example.model.Team;
import org.example.model.state.IState;
import org.example.model.state.State;
import org.example.model.tokens.Token;

import java.util.*;

public class FactoryCube implements IFactory{
    @Override
    public IState testState() {
        return null;
    }

    @Override
    public IState stateForBlackLineTest() {
        return null;
    }

    @Override
    public IState stateForWhiteLineTest() {
        return null;
    }

    @Override
    public IState emptyState() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int q = -5; q <= 5; q++) {
            for (int r = -5; r <= 5; r++) {
                int s = -q - r;
                if (Math.abs(s) <= 5) {
                    board.put(new CoordinateCube(q, r, s), null);
                }
            }
        }

        return new State(board, Team.WHITE, new ArrayList<>());
    }

    @Override
    public IState doubleLineStateTest() {
        return null;
    }
>>>>>>> Othello
}
