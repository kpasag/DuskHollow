package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.Vector2;
import com.github.kpasag.duskhollow.component.Facing;
import com.github.kpasag.duskhollow.component.Move;

/**
 * Handles the FacingSystem for the player.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class FacingSystem extends IteratingSystem {

    /**
     * Constructs the FacingSystem.
     */
    public FacingSystem() {
        super(Family.all(Facing.class, Move.class).get());
    }

    /**
     * Processes the entity with the given entity and the delta time.
     *
     * @param entity The current Entity being processed
     * @param deltaTime The delta time between the last and current frame
     */
    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        Move move = Move.MAPPER.get(entity);
        Vector2 moveDirection = move.getDirection();
        if (moveDirection.isZero()) {
            return;
        }

        Facing facing = Facing.MAPPER.get(entity);
        if (moveDirection.y > 0f) {
            facing.setDirection(Facing.FacingDirection.UP);
        } else if (moveDirection.y < 0f) {
            facing.setDirection(Facing.FacingDirection.DOWN);
        } else if (moveDirection.x > 0f) {
            facing.setDirection(Facing.FacingDirection.RIGHT);
        } else {
            facing.setDirection(Facing.FacingDirection.LEFT);
        }
    }
}
