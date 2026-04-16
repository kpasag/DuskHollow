package com.github.kpasag.duskhollow.input;

/**
 * Determines the controller state if no actions are performed
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class IdleControllerState implements ControllerState {

    /**
     * Ignores any command if the controller is left idle.
     *
     * @param command the action to be performed
     */
    @Override
    public void keyDown(Command command) {
    }

}
