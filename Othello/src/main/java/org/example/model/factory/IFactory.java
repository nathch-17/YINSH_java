package org.example.model.factory;

import org.example.model.state.IState;

public interface IFactory {

    public IState testState();

    public IState stateForBlackLineTest();

    public IState stateForWhiteLineTest();

    public IState emptyState();

    public IState doubleLineStateTest();


}
