package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.github.kpasag.duskhollow.input.Command;

import java.util.ArrayList;
import java.util.List;

/**
 * Stores input commands for an object
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class Controller implements Component {

    public static final ComponentMapper<Controller> MAPPER = ComponentMapper.getFor(Controller.class);

    private final List<Command> pressedCommands;
    private final List<Command> releasedCommands;

    /**
     * Creates an empty controller.
     * Creates empty arraylists for pressed commands and released commands.
     */
    public Controller() {
        this.pressedCommands = new ArrayList<>();
        this.releasedCommands = new ArrayList<>();
    }


    /**
     * Gets the pressed commands.
     *
     * @return the pressed commands
     */
    public List<Command> getPressedCommands() {
        return pressedCommands;
    }

    /**
     * Gets the released commands.
     *
     * @return the released commands
     */
    public List<Command> getReleasedCommands() {
        return releasedCommands;
    }
}
