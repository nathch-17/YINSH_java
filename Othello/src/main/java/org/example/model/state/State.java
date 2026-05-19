package org.example.model.state;

import enumeration.Direction;
import enumeration.Mode;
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
        Set<Coordinate> line = removeLine.getLine();
        Coordinate ring = removeLine.getRing();

        if (line == null || line.size() != 5) {
            throw new RuntimeException("La ligne doit contenir exactement 5 cases");
        }
        Team lineTeam = null;
        for (Coordinate c : line) {
            Token t = board.get(c);
            if (!(t instanceof Pawn)) {
                throw new RuntimeException("La ligne ne contient pas que des pions");
            }
            if (lineTeam == null) {
                lineTeam = t.getTeam();
            } else if (t.getTeam() != lineTeam) {
                throw new RuntimeException("Les pions ne sont pas tous de la même équipe");
            }
        }
        Token ringToken = board.get(ring);
        if (!(ringToken instanceof Ring) || ringToken.getTeam() != lineTeam) {
            throw new RuntimeException("L'anneau ne correspond pas à la bonne équipe");
        }

        Map<Coordinate, Token> newBoard = new HashMap<>(board);

        for (Coordinate c : line) {
            newBoard.put(c, null);
        }

        newBoard.put(ring, null);

        List<Set<Coordinate>> newLines = compteLesLignes(newBoard);

        Team newTurn = newLines.isEmpty() ? turn.other() : turn;

        return new State(newBoard, newTurn, newLines);

    }

    public static List<Set<Coordinate>> compteLesLignes(Map<Coordinate, Token> board) {
        List<Set<Coordinate>> result = new ArrayList<>();
        Direction[] directions = {Direction.NO, Direction.NE, Direction.E};

        for (Map.Entry<Coordinate, Token> entry : board.entrySet()) {
            if (!(entry.getValue() instanceof Pawn)) continue;

            Coordinate start = entry.getKey();
            Team team = entry.getValue().getTeam();

            for (Direction dir : directions) {
                for (Direction direction : directions) {
                    // Vérifier que c'est le début d'une ligne
                    try {
                        Coordinate prev = start.toDir(Mode.POINTY, dir.opposite());
                        Token prevToken = board.get(prev);
                        if (prevToken instanceof Pawn && prevToken.getTeam() == team) {
                            continue;
                        }
                    } catch (Exception ignored) {
                    }

                    // Compter les pions consécutifs
                    List<Coordinate> lineCoords = new ArrayList<>();
                    lineCoords.add(start);

                    try {
                        Coordinate current = start.toDir(Mode.POINTY, dir);
                        while (board.containsKey(current) && board.get(current) instanceof Pawn
                                && board.get(current).getTeam() == team) {
                            lineCoords.add(current);
                            current = current.toDir(Mode.POINTY, dir);
                        }
                    } catch (Exception ignored) {
                    }

                    if (lineCoords.size() >= 5) {
                        for (int i = 0; i <= lineCoords.size() - 5; i++) {
                            result.add(new HashSet<>(lineCoords.subList(i, i + 5)));
                        }
                    }
                }
            }
            return result;
        }
        return result;
    }
}
