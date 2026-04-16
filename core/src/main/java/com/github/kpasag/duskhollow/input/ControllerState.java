package com.github.kpasag.duskhollow.input;


/**
 * Interface for the controller button states.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public interface ControllerState {
    void keyDown(Command command);

    default void keyUp(Command command) {

    }
}
