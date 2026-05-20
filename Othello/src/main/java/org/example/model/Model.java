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
     * Définir le nouvel état de la grille
     * @param currentState état actuel
     */
    public void setCurrentState(IState currentState) {
        this.currentState = currentState;
    }

    /**
     * Déplacement vers une coordonnée
     * @param from coordonnée de départ
     * @return coordonnées
     */
    public Set<Coordinate> movesFrom(Coordinate from) { // 1
        Set<Coordinate> possibleMoves = new HashSet<>();
        return currentState.availableMoves(from);
    }

    /**
     * Déplacer un anneau
     * @param from coordonnée de départ
     * @param to coordonnée d'arrivée
     */
    public void moveRing(Coordinate from , Coordinate to) {// 2
        currentState = currentState.move(new Move(from , to));
    }

    /**
     * Obtenir la liste des coordonnées des pions sur une ligne
     * @return liste de coordonnées
     */
    public List<Set<Coordinate>> getPawnsLines() {// 3
        return currentState.lines();
    }

    /**
     * Supprimer une ligne de pions
     * @param line ligne
     * @param ring anneau
     */
    public void removeLine(Set<Coordinate> line, Coordinate ring) {// 4
        currentState = currentState.removeLine(new RemoveLine(line, ring));
    }

    /**
     * obtenir la grille
     * @return une liste de coordonnées associée a une piece de jeu
     */
    public Map<Coordinate, Token> getBoard() {// 5
        return currentState.board() ;
    }

    /**
     * Obtenir la piece de jeu sur la case s'il y a une piece dessus
     * @param c coordonnées
     * @return piece du jeu
     */
    public Token getTokenAt(Coordinate c) {// 6
        return currentState.board().get(c) ;
    }

    public boolean isInField(Coordinate c) {// 7
        return currentState.board().containsKey(c) ;
    }

    /**
     * obtenir l'anneau
     * @param team nom de la team
     * @return liste de coordonnées
     */
    public List<Coordinate> getRings(Team team) {// 8
        return currentState.rings().get(team);
    }

    /**
     * obtenir le pion
     * @param team nom de la team
     * @return liste de coordonnées
     */
    public List<Coordinate> getPawn(Team team) {// 9
        return currentState.pawns(team);
    }

    /**
     * obtenir le tour actuel
     * @return nom de la team
     */
    public Team getTurn() {// 10

        return currentState.turn();
    }

    /**
     * obtenir l'état actuel de la grille
     * @return état actuel de la grille de jeu
     */
    public IState getCurrentState() {// 11
        return currentState;
    }

    /**
     * crée un clone de la grille
     * @return le clone
     */
    @Override
    public Model clone(){
        return new Model(this.currentState);
    }


}
