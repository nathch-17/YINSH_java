package org.example.ia;

import org.example.model.actions.Action;
import org.example.model.state.State;


public interface AI {
    /**
     * Recherche qu'elle est le mouvement le plus intéréssant
     * @param state état de la grille
     * @return l'action choisie par le robot
     */
    Action chooseMove(State state);
}