package org.example.model.state;

<<<<<<< HEAD

public class IState {

=======
import iut.sae.Coordinate;
>>>>>>> Othello
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.tokens.Token;
import org.example.model.Team;

import java.util.*;

public interface IState {
    IState move(Move move);

    IState removeLine(RemoveLine removeLine);

    Set<Coordinate> availableMoves(Coordinate from);

    Map<Coordinate, Token> board();

    Map<Team, List<Coordinate>> rings();

    List<Set<Coordinate>> lines();

    Team turn();

    static List<Set<Coordinate>> getPawnsLines(Map<Coordinate, Token> board) {
        return null; // à implémenter
    }
<<<<<<< HEAD

=======
>>>>>>> Othello
}
