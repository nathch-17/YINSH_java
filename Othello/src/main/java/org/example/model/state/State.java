package org.example.model.state;

<<<<<<< HEAD
<<<<<<< HEAD
public class State {
=======
import org.example.model.Team;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.tokens.Token;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
=======
import iut.sae.Coordinate;
import org.example.model.Team;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.*;
>>>>>>> Othello

public class State implements IState{
    private Map<Coordinate, Token> board;
    private Team turn;
    private List<Set<Coordinate>> lines;

    public State(Map<Coordinate, Token> board, Team turn, List<Set<Coordinate>> lines){
        this.board = board;
        this.turn = turn;
        this.lines = lines;
    }

    public boolean isInFiled(Coordinate c){
        return board.containsKey(c);
    }

    public Team winner(){
        return null;
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        State state = (State) o;
        return Objects.equals(board, state.board) &&
                turn == state.turn &&
                Objects.equals(lines, state.lines);
    }

    public int hashCode() {
        return Objects.hash(board, turn, lines);
    }

    @Override
    public IState move(Move move) {
        return null;
    }

    @Override
    public IState removeLine(RemoveLine removeLine) {
        return null;
    }

    @Override
    public Set<Coordinate> availableMoves(Coordinate from) {
        return Set.of();
    }

    @Override
    public Map<Coordinate, Token> board() {
<<<<<<< HEAD
        return Map.of();
=======
        return board;
>>>>>>> Othello
    }

    @Override
    public Map<Team, List<Coordinate>> rings() {
<<<<<<< HEAD
        return Map.of();
=======

        Map<Team, List<Coordinate>> result = new HashMap<>();
        result.put(Team.BLACK, new ArrayList<>());
        result.put(Team.WHITE, new ArrayList<>());
        for (Map.Entry<Coordinate, Token> entry : board.entrySet()) {
            if (entry.getValue() instanceof Ring) {
                result.get(entry.getValue().getTeam()).add(entry.getKey());
            }
        }
        return result;
>>>>>>> Othello
    }

    @Override
    public List<Set<Coordinate>> lines() {
<<<<<<< HEAD
        return List.of();
=======
        return lines;
>>>>>>> Othello
    }

    @Override
    public Team turn() {
<<<<<<< HEAD
        return null;
    }
>>>>>>> Enzo
=======
        return turn;
    }
>>>>>>> Othello
}
