package org.example.model.factory;

import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import iut.sae.CoordinateDoubled;
import org.example.model.Team;
import org.example.model.state.IState;
import org.example.model.state.State;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.*;

public class FactoryCube implements IFactory{
    /**
     * methode de test en créant un grille deja commencer
     * @return l'état de la nouvelle grille
     */
    @Override
    public IState testState() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int q = -5; q <= 5; q++) {
            for (int r = -5; r <= 5; r++) {
                int s = -q - r;
                if (Math.abs(s) <= 5) {
                    board.put(new CoordinateCube(q, r, s), null);
                }
            }
        }

        board.put(new CoordinateCube(3, -4, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(5, -4, -1), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(0, -2, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-1, -2, 3), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(2, -2, 0), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(3, -2, -1), new Ring(Team.WHITE));
        board.put(new CoordinateCube(4, -2, -2), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-3, -1, 4), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-1, -1, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, 0, -1), new Ring(Team.BLACK));
        board.put(new CoordinateCube(2, 0, -2), new Ring(Team.BLACK));
        board.put(new CoordinateCube(3, 0, -3), new Ring(Team.WHITE));
        board.put(new CoordinateCube(4, 0, -4), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-4, 1, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, 1, -2), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-3, 3, 0), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(-2, 3, -1), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-5, 4, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-2, 4, -2), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-2, 5, -3), new Pawn(Team.WHITE));

        return new State(board, Team.WHITE, IState.getPawnsLines(board), Mode.FLAT);
    }

    /**
     * Methode de test en créant une grille deja commencer avec une ligne pour les noirs
     * @return l'état de la nouvelle grille
     */
    @Override
    public IState stateForBlackLineTest() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int q = -5; q <= 5; q++) {
            for (int r = -5; r <= 5; r++) {
                int s = -q - r;
                if (Math.abs(s) <= 5) {
                    board.put(new CoordinateCube(q, r, s), null);
                }
            }
        }

        board.put(new CoordinateCube(0, 0, 0), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(2, -5, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -4, 4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(2, -4, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(3, -4, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(5, -4, -1), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(0, -3, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(2,-3, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -2, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, -2, 1), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(2, -2, 0), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(3,-2, -1), new Ring(Team.WHITE));
        board.put(new CoordinateCube(4, -2, -2), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-3,-1, 4), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-1, -1, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -1, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(3, -1, -2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(4,-1, -3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(5, -1, -4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, 0, -1), new Ring(Team.BLACK));
        board.put(new CoordinateCube(2, 0, -2), new Ring(Team.BLACK));
        board.put(new CoordinateCube(3, 0, -3), new Ring(Team.WHITE));
        board.put(new CoordinateCube(4, 0, -4), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-5,1, 4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-4, 1, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-3, 1, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-2, 1, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, 1, -2), new Ring(Team.WHITE));
        board.put(new CoordinateCube(3, 1, -4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-5, 2, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, 2, -2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-5, 3, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-3, 3, 0), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(-2, 3, -1), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-1, 3, -2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, 3, -3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, 3, -4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(2, 3, -5), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-5, 4, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-2, 4, -2), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-2, 5, -3), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(-1, 5, -4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, 0, 0), new Pawn(Team.BLACK));

        return new State(board, Team.WHITE, IState.getPawnsLines(board), Mode.FLAT);
    }

    /**
     * Methode de test en créant une grille deja commencer avec une ligne pour les blancs
     * @return l'état de la nouvelle grille
     */
    @Override
    public IState stateForWhiteLineTest() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int q = -5; q <= 5; q++) {
            for (int r = -5; r <= 5; r++) {
                int s = -q - r;
                if (Math.abs(s) <= 5) {
                    board.put(new CoordinateCube(q, r, s), null);
                }
            }
        }

        board.put(new CoordinateCube(2, -5, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -4, 4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(2, -4, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(3, -4, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(5, -4, -1), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(0, -3, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(2,-3, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -2, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, -2, 1), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(2, -2, 0), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(3,-2, -1), new Ring(Team.WHITE));
        board.put(new CoordinateCube(4, -2, -2), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-3,-1, 4), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-1, -1, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -1, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(3, -1, -2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(4,-1, -3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(5, -1, -4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, 0, 0), new Ring(Team.BLACK));
        board.put(new CoordinateCube(1, 0, -1), new Ring(Team.BLACK));
        board.put(new CoordinateCube(2, 0, -2), new Ring(Team.BLACK));
        board.put(new CoordinateCube(3, 0, -3), new Ring(Team.WHITE));
        board.put(new CoordinateCube(4, 0, -4), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-5,1, 4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-4, 1, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-3, 1, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-2, 1, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-1, 1, 0), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, 1, -2), new Ring(Team.WHITE));
        board.put(new CoordinateCube(3, 1, -4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-5, 2, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, 2, -2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-5, 3, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-3, 3, 0), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(-2, 3, -1), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-1, 3, -2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, 3, -3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, 3, -4), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(2, 3, -5), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-5, 4, 1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-2, 4, -2), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-2, 5, -3), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(-1, 5, -4), new Pawn(Team.BLACK));

        return new State(board, Team.WHITE, IState.getPawnsLines(board), Mode.FLAT);
    }

    /**
     * methode créant un grille vide
     * @return l'état de la nouvelle grille vide
     */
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

        return new State(board, Team.WHITE, new ArrayList<>(), Mode.FLAT);
    }

    /**
     * Methode de test en créant une grille deja commencer avec une ligne pour les noirs et une pour les blancs
     * @return l'état de la nouvelle grille
     */
    @Override
    public IState doubleLineStateTest() {
        Map<Coordinate, Token> board = new HashMap<>();

        for (int q = -5; q <= 5; q++) {
            for (int r = -5; r <= 5; r++) {
                int s = -q - r;
                if (Math.abs(s) <= 5) {
                    board.put(new CoordinateCube(q, r, s), null);
                }
            }
        }

        board.put(new CoordinateCube(3, -3, 0), new Ring(Team.WHITE));
        board.put(new CoordinateCube(5, -3, -2), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-1, -2, 3), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(0, -2, 2), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(1, -2, 1), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(2, -2, 0), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(3, -2, -1), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(-3, -1, 4), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-1, -1, 2), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(0, -1, 1), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(1, -1, 0), new Pawn(Team.BLACK));
        board.put(new CoordinateCube(2, -1, -1), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(3, -1, -2), new Pawn(Team.WHITE));
        board.put(new CoordinateCube(1, 0, -1), new Ring(Team.BLACK));
        board.put(new CoordinateCube(2, 0, -2), new Ring(Team.BLACK));
        board.put(new CoordinateCube(3, 0, -3), new Ring(Team.WHITE));
        board.put(new CoordinateCube(4, 0, -4), new Ring(Team.WHITE));
        board.put(new CoordinateCube(1, 1, -2), new Ring(Team.WHITE));
        board.put(new CoordinateCube(-2, 3, -1), new Ring(Team.BLACK));
        board.put(new CoordinateCube(-2, 4, -2), new Ring(Team.BLACK));

        return new State(board, Team.WHITE, IState.getPawnsLines(board), Mode.FLAT);

    }
}
