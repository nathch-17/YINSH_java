package org.example.model.state;

import enumeration.Direction;
import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import org.example.model.Team;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.lang.reflect.InvocationTargetException;
import java.security.InvalidParameterException;
import java.util.*;

public class State implements IState{
    private Map<Coordinate, Token> board;
    private Team turn;
    private List<Set<Coordinate>> lines;
    private Mode mode;
    private static final List<Direction> AXES_POINTY = List.of(
            Direction.E,Direction.NE,Direction.SE
    );
    private static final List<Direction> AXES_FLAT = List.of(
            Direction.N,Direction.NE,Direction.SE
    );
    public State(Map<Coordinate, Token> board, Team turn, List<Set<Coordinate>> lines,Mode mode){
        this.board = board;
        this.turn = turn;
        this.lines = lines;
        this.mode = mode;
    }

    public boolean isInFiled(Coordinate c){
        return board.containsKey(c);
    }

    @Override
    public Team winner(){
        int whiteRings = 0;
        int blackRings = 0;

        for (Token t : board.values()) {
            if (t instanceof Ring && t.getTeam() == Team.WHITE) whiteRings++;
            if (t instanceof Ring && t.getTeam() == Team.BLACK) blackRings++;
        }

        if (whiteRings == 5 && blackRings == 5) return null;

        if (5 - whiteRings >= 3) return Team.WHITE;
        if (5 - blackRings >= 3) return Team.BLACK;

        return null;
    }

    @Override
    public IState removeToken(Coordinate c) {
        Map<Coordinate, Token> newBoard = new HashMap<>(board);
        newBoard.put(c,null);
        List<Set<Coordinate>> newLines = IState.getPawnsLines(newBoard);
        return new State(newBoard, turn, newLines, mode);
    }



    @Override
    public IState toggleToken(Coordinate position, Team team, Class<?> token) {

        Token newToken;
        try {

          newToken =  (Token)token.getConstructors()[0].newInstance(team);

        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        }

        Map<Coordinate, Token> newBoard = new HashMap<>(board);

        Token existing = newBoard.get(position);

        if(existing != null
            &&(existing.getClass() == newToken.getClass())
            &&(existing.getTeam() == newToken.getTeam())){
            newBoard.remove(position);
        } else{
            newBoard.put(position,newToken);
        }

        return new State(newBoard,turn,lines,mode);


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

        if (!lines.isEmpty()) {
            throw new RuntimeException("Il y a une ligne a supprimer avant de jouer");
        }

        if (!board.containsKey(from) || !board.containsKey(to)) {
            throw new IndexOutOfBoundsException("Coordonnée hors du terrain");
        }

        Token token = board.get(from);
        if (!(token instanceof Ring) || token.getTeam() != turn) {
            throw new IllegalArgumentException("La case de départ ne contient pas un anneau du joueur courant");

        }



        if (!availableMoves(from).contains(to)) {
            throw new IllegalArgumentException("La case d'arrivée n'est pas atteignable");

        }

        Map<Coordinate, Token> newBoard = new HashMap<>(board);

        Token ring = newBoard.get(from);

        newBoard.put(from, new Pawn(ring.getTeam()));

        List<Coordinate> path = from.between(mode, to);
        for (Coordinate c : path) {
            Token t = newBoard.get(c);
            if (t instanceof Pawn pawn) {
                Pawn flipped = (Pawn) pawn.clone();
                flipped.changeTeam();
                newBoard.put(c, flipped);
            }
        }


        newBoard.put(to, ring.clone());
        Team nextTurn;
        if (turn == Team.WHITE) nextTurn = Team.BLACK;
        else nextTurn = Team.WHITE;

        List<Set<Coordinate>> newLines = IState.getPawnsLines(newBoard);

        return new State(newBoard, nextTurn, newLines, mode);


    }


    @Override
    public Set<Coordinate> availableMoves(Coordinate from) {
        Set<Coordinate> result = new HashSet<>();
        for (Direction dir : Direction.values()) {
            try {

                Coordinate current = from.toDir(mode, dir);
                boolean hasJumpedPawn = false;
                while (isInFiled(current)) {
                    Token t = board.get(current);
                    if (t instanceof Ring) {
                        break;
                    } else if (t instanceof Pawn) {
                        hasJumpedPawn = true;
                        current = current.toDir(mode, dir);
                    } else {
                        if (!hasJumpedPawn) {
                            result.add(current);
                            current = current.toDir(mode, dir);
                        } else {
                            result.add(current);
                            break;
                        }
                    }
                }


            } catch (InvalidParameterException e) {
                continue; // incompatble abec le mode
            }
        }
        return result;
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
    public List<Coordinate> pawns(Team team) {
        List<Coordinate> result = new ArrayList<>();
        for(Map.Entry<Coordinate, Token> entry : board.entrySet()){
            if(entry.getValue() instanceof Pawn p && p.getTeam() == team){
                result.add(entry.getKey());
            }
        }
        return result;
    }

    @Override
    public IState removeLine(RemoveLine removeLine){

        if(lines.isEmpty()){
            throw new RuntimeException("Aucune ligne à supprimer");
        }

        if(removeLine.getLine().size() != 5){
            throw new RuntimeException("La ligne doit contenir exactement 5 cases");
        }
        if (!lines.contains(removeLine.getLine())) {
            throw new RuntimeException("Cette ligne n'existe pas sur le plateau");
        }

        Team lineTeam = null;
        for (Coordinate c : removeLine.getLine()) {
            Token t = board.get(c);
            if (!(t instanceof Pawn)) {
                throw new RuntimeException("Une case de la ligne ne contient pas un pion");
            }
            if (lineTeam == null) {
                lineTeam = t.getTeam();
            } else if (t.getTeam() != lineTeam) {
                throw new RuntimeException("Les pions ne sont pas tous de la même équipe");
            }
        }

        Token ring = board.get(removeLine.getRing());
        if (!(ring instanceof Ring) || ring.getTeam() != turn) {
            throw new RuntimeException("La coordonnée ne contient pas un anneau du joueur courant");
        }

        Map<Coordinate, Token> newBoard = new HashMap<>(board);

        for(Coordinate c : removeLine.getLine()){//Retire les pions de la ligne
            newBoard.put(c, null);

        }

        newBoard.put(removeLine.getRing(), null);//Retire l'anneau
        List<Set<Coordinate>> newLines = IState.getPawnsLines(newBoard);

        return new State(newBoard, turn, newLines,mode);

    }

    public Mode getMode() {
        return mode;
    }
}
