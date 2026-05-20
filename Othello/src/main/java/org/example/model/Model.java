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

    /**
     * definir le nouvelle etat de la grille
     * @param currentState
     */
    public void setCurrentState(IState currentState) {
        this.currentState = currentState;
    }

    /**
     * deplacement vers une coordonnées
     * @param from
     * @return
     */
    public Set<Coordinate> movesFrom(Coordinate from) { // 1
        Set<Coordinate> possibleMoves = new HashSet<>();
        return currentState.availableMoves(from);
    }

    /**
     * deplacer une anneau
     * @param from
     * @param to
     */
    public void moveRing(Coordinate from , Coordinate to) {// 2
        currentState = currentState.move(new Move(from , to));
    }

    /**
     * obtenir la liste des coordonnées des pions sur une ligne
     * @return
     */
    public List<Set<Coordinate>> getPawnsLines() {// 3
        return currentState.lines();
    }

    /**
     * supremier une ligne de pions
     * @param line
     * @param ring
     */
    public void removeLine(Set<Coordinate> line, Coordinate ring) {// 4
        currentState = currentState.removeLine(new RemoveLine(line, ring));
    }

    /**
     * obtenir la grille
     * @return
     */
    public Map<Coordinate, Token> getBoard() {// 5
        return currentState.board() ;
    }

    /**
     * obtenir la piece de jeu sur la case si il y a une piece dessus
     * @param c
     * @return
     */
    public Token getTokenAt(Coordinate c) {// 6
        return currentState.board().get(c) ;
    }

    public boolean isInField(Coordinate c) {// 7
        return currentState.board().containsKey(c) ;
    }

    /**
     * obtenir l'anneau
     * @param team
     * @return
     */
    public List<Coordinate> getRings(Team team) {// 8
        return currentState.rings().get(team);
    }

    /**
     * obtenir le pions
     * @param team
     * @return
     */
    public List<Coordinate> getPawn(Team team) {// 9
        return currentState.pawns(team);
    }

    /**
     * obtenir le tour actuelle
     * @return
     */
    public Team getTurn() {// 10

        return currentState.turn();
    }

    /**
     * obtenir l'etat actulle de la grille
     * @return
     */
    public IState getCurrentState() {// 11
        return currentState;
    }

    /**
     * crée un clone de la grille
     * @return
     */
    @Override
    public Model clone(){
        return new Model(this.currentState);
    }


}
