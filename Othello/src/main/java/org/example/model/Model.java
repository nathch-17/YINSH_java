package org.example.model;

import iut.sae.Coordinate;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.state.IState;
import org.example.model.tokens.Token;

import java.util.*;

public class Model {
    private IState currentState;

    public Model (IState state) {
        this.currentState = state;
    }

    public void setCurrentState(IState currentState) {
        this.currentState = currentState;
    }

    public Set<Coordinate> movesFrom(Coordinate from) { // 1
        Set<Coordinate> possibleMoves = new HashSet<>();
        return currentState.availableMoves(from);
    }

    public void moveRing(Coordinate from , Coordinate to) {// 2
        currentState = currentState.move(new Move(from , to)) ;
    }

    public List<Set<Coordinate>> getPawnsLines() {// 3
        return currentState.lines();
    }

    public void removeLine(Set<Coordinate> line, Coordinate ring) {// 4
        currentState =currentState.removeLine(new RemoveLine(line , ring)) ;
    }

    public Map<Coordinate, Token> getBoard() {// 5
        return currentState.board() ;
    }

    public Token getTokenAt(Coordinate c) {// 6
        return currentState.board().get(c) ;
    }

    public boolean isInField(Coordinate c) {// 7
        return currentState.board().containsKey(c) ;
    }

    public List<Coordinate> getRings(Team team) {// 8
        return currentState.rings().get(team);
    }

    public List<Coordinate> getPawn(Team team) {// 9
        return currentState.pawns(team);
    }

    public Team getTurn() {// 10

        return currentState.turn();
    }

    public IState getCurrentState() {// 11
        return currentState;
    }

    @Override
    public Model clone(){
        return new Model(this.currentState);
    }


}
