package org.example.model.factory;

import enumeration.Mode;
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

        for (int row = 0; row <= 10; row++) {
            int rayon = 5 - Math.abs(5 - row);
            int colStart = 9 - (5 + rayon);
            int colEnd   = 9 + (5 + rayon);
            for (int col = colStart; col <= colEnd; col += 2) {
                board.put(new CoordinateDoubled(row, col), null);
            }
        }

        return new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
    }

    @Override
    public IState doubleLineStateTest() {
        return null;
    }
}
