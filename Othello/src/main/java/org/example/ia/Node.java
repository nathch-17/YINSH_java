package org.example.ia;

import org.example.model.state.IState;
import org.example.model.actions.Action;
import org.example.model.state.State;

public class Node {

    private final IState state;
    private final Node   parent;
    private final Action action;

    /**
     * Constructeur d'un nœud
     * @param state état actuel de la grille de jeu
     * @param parent noeud parent
     * @param action action a tester
     */
    public Node(IState state, Node parent, Action action) {
        this.state  = state;
        this.parent = parent;
        this.action = action;
    }

    public IState getState()  { return state;  }
    public Node   getParent() { return parent; }
    public Action getAction() { return action; }
}