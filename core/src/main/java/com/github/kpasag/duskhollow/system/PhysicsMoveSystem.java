package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.github.kpasag.duskhollow.component.Move;
import com.github.kpasag.duskhollow.component.Physic;

/**
 * Handles the player movement.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class PhysicsMoveSystem extends IteratingSystem {
    private final Vector2 normalizedDirection = new Vector2();

    /**
     * Creates a system for all objects that contain specific components.
     * Move and Physic.
     */
    public PhysicsMoveSystem() {
        super(Family.all(Physic.class, Move.class).get());
    }

    /**
     * Updates the movement of a single object.
     *
     * @param entity the object being updated
     * @param deltaTime the time between frames
     */
    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        Move move = Move.MAPPER.get(entity);
        Body body = Physic.MAPPER.get(entity).getBody();
        if (move.isRooted() || move.getDirection().isZero()) {
            body.setLinearVelocity(0f, 0f);
            return;
        }
        normalizedDirection.set(move.getDirection()).nor();
        body.setLinearVelocity(
            move.getMaxSpeed() * normalizedDirection.x,
            move.getMaxSpeed() * normalizedDirection.y
        );
    }
}
