package com.github.kpasag.duskhollow.input;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.github.kpasag.duskhollow.component.Controller;

/**
 * Class that determines action based on what the key is doing.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class GameControllerState implements ControllerState{

    private final ImmutableArray<Entity> controllerEntities;

    /**
     * Creates a controller state for all objects that have property Conrtroller.
     *
     * @param engine the game engine
     */
    public GameControllerState(Engine engine) {
        this.controllerEntities = engine.getEntitiesFor(Family.all(Controller.class).get());
    }

    /**
     * Adds the command if a key is pressed down.
     *
     * @param command the action to be performed
     */
    @Override
    public void keyDown(Command command) {
        for (Entity entity : controllerEntities) {
            Controller.MAPPER.get(entity).getPressedCommands().add(command);
        }
    }

    /**
     * Releases the command if the key is not pressed.
     *
     * @param command the action being performed
     */
    @Override
    public void keyUp(Command command) {
        for (Entity entity : controllerEntities) {
            Controller.MAPPER.get(entity).getReleasedCommands().add(command);
        }
    }
}
