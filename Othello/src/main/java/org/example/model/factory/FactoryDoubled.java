package org.example.model.factory;

<<<<<<< HEAD
public class FactoryDoubled {
=======
import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;
import org.example.model.Team;
import org.example.model.state.IState;
import org.example.model.state.State;
import org.example.model.tokens.Token;

import java.util.*;

public class FactoryDoubled implements IFactory{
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

        for (int y = 0; y <= 10; y++) {
            int rayon = 5 - Math.abs(5 - y);
            int colStart = 9 - (5 + rayon);
            int colEnd = 9 + (5 + rayon);
            for (int x = colStart; x <= colEnd; x += 2) {
                board.put(new CoordinateDoubled(y, x), null);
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
