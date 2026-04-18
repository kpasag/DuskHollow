package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.github.kpasag.duskhollow.component.Attack;
import com.github.kpasag.duskhollow.component.Controller;
import com.github.kpasag.duskhollow.component.Move;
import com.github.kpasag.duskhollow.input.Command;

/**
 * System that translates player input into movement and attacks.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 *
 * @version 1.0
 */
public class ControllerSystem extends IteratingSystem {

    /**
     * Constructs the controller system.
     */
    public ControllerSystem() {
        super(Family.all(Controller.class).get());
    }

    /**
     * Processes pressed and unpressed commands for the entity.
     *
     * @param entity the object to check
     * @param deltaTime the time between each frame
     */
    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        Controller controller = Controller.MAPPER.get(entity);
        if (controller.getPressedCommands().isEmpty() && controller.getReleasedCommands().isEmpty()) {
            return;
        }


        for (Command command : controller.getPressedCommands()) {
            switch (command) {
                case UP -> moveEntity(entity, 0f, 1f);
                case LEFT -> moveEntity(entity, -1f, 0f);
                case DOWN -> moveEntity(entity, 0f, -1f);
                case RIGHT -> moveEntity(entity, 1f, 0f);
                case SELECT -> startEntityAttack(entity);
            }
        }
        controller.getPressedCommands().clear();

        for (Command command : controller.getReleasedCommands()) {
            switch (command) {
                case UP -> moveEntity(entity, 0f, -1f);
                case LEFT -> moveEntity(entity, 1f, 0f);
                case DOWN -> moveEntity(entity, 0f, 1f);
                case RIGHT -> moveEntity(entity, -1f, 0f);
            }
        }
        controller.getReleasedCommands().clear();
    }

    private void startEntityAttack(Entity entity) {
        Attack attack = Attack.MAPPER.get(entity);
        if (attack != null && attack.canAttack()) {
            attack.startAttack();
        }
    }

    private void moveEntity(Entity entity, float directionX, float directionY) {
        Move move = Move.MAPPER.get(entity);
        if (move == null) return;

        move.getDirection().x += directionX;
        move.getDirection().y += directionY;
    }

}
