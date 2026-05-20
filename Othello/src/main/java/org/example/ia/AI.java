package org.example.ia;

import org.example.model.state.IState;
import org.example.model.actions.Action;
import org.example.model.state.State;


public interface AI {
    Action chooseMove(State state);
}