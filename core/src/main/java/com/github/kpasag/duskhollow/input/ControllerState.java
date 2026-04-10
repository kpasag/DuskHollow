package com.github.kpasag.duskhollow.input;

public interface ControllerState {
    void keyDown(Command command);

    default void keyUp(Command command) {

    }
}
