package org.example.model.state;

import iut.sae.Coordinate;
import org.example.model.Team;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.*;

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


        Coordinate from = move.getFrom();
        Coordinate to = move.getTo();

        Map<Coordinate, Token> newBoard = new HashMap<>(board);

        Token ring = newBoard.get(from);

        newBoard.put(from, new Pawn(ring.getTeam()));

        List<Coordinate> path = from.between(mode,to);

        for (Coordinate c : path){
            Token t = newBoard.get(c);
            if(t instanceof Pawn pawn){
                Pawn flipped = (Pawn) pawn.clone();
                flipped.changeTeam();
                newBoard.put(c, flipped);
            }
        }

        newBoard.put(to,ring.clone());
        Team nextTurn;

        if(turn == Team.WHITE) nextTurn = Team.BLACK;
        else nextTurn = Team.WHITE;

        return new State(newBoard,nextTurn,);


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
        return board;
    }

    @Override
    public Map<Team, List<Coordinate>> rings() {

        Map<Team, List<Coordinate>> result = new HashMap<>();
        result.put(Team.BLACK, new ArrayList<>());
        result.put(Team.WHITE, new ArrayList<>());
        for (Map.Entry<Coordinate, Token> entry : board.entrySet()) {
            if (entry.getValue() instanceof Ring) {
                result.get(entry.getValue().getTeam()).add(entry.getKey());
            }
        }
        return result;
    }


    @Override
    public List<Set<Coordinate>> lines() {
        return lines;
    }

    @Override
    public Team turn() {
        return turn;
    }

    @Override
    public IState removeLine(RemoveLine removeLine){
        Map<Coordinate, Token> newBoard = new HashMap<>(board);

        for(Coordinate c : removeLine.getLine()){//Retire les pions de la ligne
            newBoard.remove(c);

        }

        newBoard.remove(removeLine.getRing());//Retire l'anneau
        List<Set<Coordinate>> newLines = compteLesLignes(newBoard);

        return new State(newBoard, turn, newLines);

    }

    public List<Set<Coordinate>> compteLesLignes(HashMap<> board){


    }
}
