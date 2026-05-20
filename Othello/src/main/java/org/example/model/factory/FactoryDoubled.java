package org.example.model.factory;

import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;
import org.example.model.Team;
import org.example.model.state.IState;
import org.example.model.state.State;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.*;

public class FactoryDoubled implements IFactory{

    /**
     * methode de test en créant un grille deja commencer
     * @return l'état de la nouvelle grille
     */
    @Override
    public IState testState() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int y = 0; y <= 10; y++) {
            int rayon = 5 - Math.abs(5 - y);
            int colStart = 9 - (5 + rayon);
            int colEnd = 9 + (5 + rayon);
            for (int x = colStart; x <= colEnd; x += 2) {
                board.put(new CoordinateDoubled(y, x), null);
            }
        }

        board.put(new CoordinateDoubled(1, 11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1, 15), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(3, 7), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3, 9), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(3, 11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3, 13), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(3, 15), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(4, 2), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(4, 6), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(5, 11), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(5, 13), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(5, 15), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(5, 17), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(6, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6, 12), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(8, 6), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(8, 8), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(9, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(9, 9), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(10, 10), new Pawn(Team.WHITE));

        return new State(board, Team.WHITE, IState.getPawnsLines(board), Mode.POINTY);
    }

    /**
     * Methode de test en créant une grille deja commencer avec une ligne pour les noirs
     * @return l'état de la nouvelle grille
     */
    @Override
    public IState stateForBlackLineTest() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int y = 0; y <= 10; y++) {
            int rayon = 5 - Math.abs(5 - y);
            int colStart = 9 - (5 + rayon);
            int colEnd = 9 + (5 + rayon);
            for (int x = colStart; x <= colEnd; x += 2) {
                board.put(new CoordinateDoubled(y, x), null);
            }
        }

        board.put(new CoordinateDoubled(0,8), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1,5), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1,9), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1,11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1,15), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(2,6), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(2,10), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,7), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,9), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(3,11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,13), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(3,15), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(4,2), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(4,6), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,8), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,12), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,14), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,16), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,18), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(5,11), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(5,13), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(5,15), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(5,17), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(6,0), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,2), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,4), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,6), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,12), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(6,16), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(7,1), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(7,11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,2), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,6), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(8,8), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(8,10), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,12), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,14), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,16), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(9,3), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(9,9), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(10,10), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(10, 12), new Pawn(Team.BLACK));

        return new State(board, Team.WHITE, IState.getPawnsLines(board), Mode.POINTY);
    }

    /**
     * Methode de test en créant une grille deja commencer avec une ligne pour les blancs
     * @return l'état de la nouvelle grille
     */
    @Override
    public IState stateForWhiteLineTest() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int y = 0; y <= 10; y++) {
            int rayon = 5 - Math.abs(5 - y);
            int colStart = 9 - (5 + rayon);
            int colEnd = 9 + (5 + rayon);
            for (int x = colStart; x <= colEnd; x += 2) {
                board.put(new CoordinateDoubled(y, x), null);
            }
        }

        board.put(new CoordinateDoubled(0,8), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1,5), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1,9), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1,11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(1,15), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(2,6), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(2,10), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,7), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,9), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(3,11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,13), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(3,15), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(4,2), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(4,6), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,8), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,14), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,16), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,18), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(5,9), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(5,11), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(5,13), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(5,15), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(5,17), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(6,0), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,2), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,4), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,6), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,8), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(6,12), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(6,16), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(7,1), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(7,11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,2), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,6), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(8,8), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(8,10), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,12), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,14), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(8,16), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(9,3), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(9,9), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(10,10), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(10, 12), new Pawn(Team.BLACK));

        return new State(board, Team.WHITE, IState.getPawnsLines(board), Mode.POINTY);
    }

    /**
     * methode créant un grille vide
     * @return l'état de la nouvelle grille vide
     */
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

        return new State(board, Team.WHITE, new ArrayList<>(), Mode.POINTY);
    }

    /**
     * Methode de test en créant une grille deja commencer avec une ligne pour les noirs et une pour les blancs
     * @return l'état de la nouvelle grille
     */
    @Override
    public IState doubleLineStateTest() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int y = 0; y <= 10; y++) {
            int rayon = 5 - Math.abs(5 - y);
            int colStart = 9 - (5 + rayon);
            int colEnd = 9 + (5 + rayon);
            for (int x = colStart; x <= colEnd; x += 2) {
                board.put(new CoordinateDoubled(y, x), null);
            }
        }

        board.put(new CoordinateDoubled(2,12), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(2,16), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(3,5), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,7), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,9), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,11), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(3,13), new Pawn(Team.BLACK));
        board.put(new CoordinateDoubled(4,2), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(4,6), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(4,8), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(4,10), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(4,12), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(4,14), new Pawn(Team.WHITE));
        board.put(new CoordinateDoubled(5,11), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(5,13), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(5,15), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(5,17), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(6,12), new Ring(Team.WHITE));
        board.put(new CoordinateDoubled(8,8), new Ring(Team.BLACK));
        board.put(new CoordinateDoubled(9,9), new Ring(Team.BLACK));

        return new State(board, Team.WHITE, IState.getPawnsLines(board), Mode.POINTY);
    }
}
