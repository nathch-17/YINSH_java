package org.example.ia;

import org.example.model.state.IState;
import org.example.model.actions.Action;


public interface AI {
    Action chooseMove(IState state);
}